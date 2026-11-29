// default package

import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.os.Build;
import android.text.TextUtils;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ss4 implements h74 {
    public static final qj4 d = new qj4((byte) 17);
    public final UUID a;
    public final MediaDrm b;
    public int c;

    public ss4(UUID uuid) {
        uuid.getClass();
        UUID uuid2 = o61.c;
        kze.e("Use C.CLEARKEY_UUID instead", !uuid2.equals(uuid));
        this.a = uuid;
        MediaDrm mediaDrm = new MediaDrm((Build.VERSION.SDK_INT >= 27 || !uuid.equals(o61.d)) ? uuid : uuid2);
        this.b = mediaDrm;
        this.c = 1;
        if (o61.e.equals(uuid)) {
            HashSet hashSet = ev6.a;
            if ("ASUS_Z00AD".equals(Build.MODEL)) {
                mediaDrm.setPropertyString("securityLevel", "L3");
            }
        }
    }

    @Override // h74
    public final Map b(byte[] bArr) {
        return this.b.queryKeyStatus(bArr);
    }

    @Override // h74
    public final g74 d() {
        MediaDrm.ProvisionRequest provisionRequest = this.b.getProvisionRequest();
        return new g74(provisionRequest.getDefaultUrl(), provisionRequest.getData());
    }

    @Override // h74
    public final qs4 g(byte[] bArr) {
        int i = Build.VERSION.SDK_INT;
        UUID uuid = this.a;
        if (i < 27 && Objects.equals(uuid, o61.d)) {
            uuid = o61.c;
        }
        return new qs4(uuid, bArr);
    }

    @Override // h74
    public final byte[] h() {
        return this.b.openSession();
    }

    @Override // h74
    public final void i(byte[] bArr, byte[] bArr2) {
        this.b.restoreKeys(bArr, bArr2);
    }

    @Override // h74
    public final void k(byte[] bArr) {
        this.b.closeSession(bArr);
    }

    @Override // h74
    public final byte[] l(byte[] bArr, byte[] bArr2) {
        if (o61.d.equals(this.a) && Build.VERSION.SDK_INT < 27) {
            try {
                JSONObject jSONObject = new JSONObject(ifc.r(bArr2));
                StringBuilder sb = new StringBuilder("{\"keys\":[");
                JSONArray jSONArray = jSONObject.getJSONArray("keys");
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (i != 0) {
                        sb.append(",");
                    }
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    sb.append("{\"k\":\"");
                    sb.append(jSONObject2.getString("k").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kid\":\"");
                    sb.append(jSONObject2.getString("kid").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kty\":\"");
                    sb.append(jSONObject2.getString("kty"));
                    sb.append("\"}");
                }
                sb.append("]}");
                bArr2 = sb.toString().getBytes(StandardCharsets.UTF_8);
            } catch (JSONException e) {
                rid.d("ClearKeyUtil", "Failed to adjust response data: ".concat(ifc.r(bArr2)), e);
            }
        }
        return this.b.provideKeyResponse(bArr, bArr2);
    }

    @Override // h74
    public final void m(final p15 p15Var) {
        this.b.setOnEventListener(new MediaDrm.OnEventListener(this) { // from class: rs4
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                d1 d1Var = ((ec3) p15Var.a).N;
                d1Var.getClass();
                d1Var.obtainMessage(i, bArr).sendToTarget();
            }
        });
    }

    @Override // h74
    public final void o(byte[] bArr) {
        this.b.provideProvisionResponse(bArr);
    }

    @Override // h74
    public final synchronized void release() {
        int i = this.c - 1;
        this.c = i;
        if (i == 0) {
            this.b.release();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x019e, code lost:
    
        if ("AFTT".equals(r5) == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x01a4, code lost:
    
        if (r5 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0235, code lost:
    
        if (j$.util.Objects.equals(r3, "aidl-1") == false) goto L103;
     */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0248  */
    @Override // h74
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final f74 t(byte[] bArr, List list, int i, HashMap hashMap) {
        byte[] bArr2;
        String str;
        String str2;
        os3 os3Var;
        byte[] bArr3;
        h09 b;
        UUID uuid = this.a;
        os3 os3Var2 = null;
        if (list != null) {
            if (o61.e.equals(uuid)) {
                if (Build.VERSION.SDK_INT >= 28 && list.size() > 1) {
                    os3 os3Var3 = (os3) list.get(0);
                    int i2 = 0;
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        os3 os3Var4 = (os3) list.get(i3);
                        byte[] bArr4 = os3Var4.e;
                        bArr4.getClass();
                        if (Objects.equals(os3Var4.d, os3Var3.d) && Objects.equals(os3Var4.c, os3Var3.c) && vze.b(bArr4) != null) {
                            i2 += bArr4.length;
                        }
                    }
                    byte[] bArr5 = new byte[i2];
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        byte[] bArr6 = ((os3) list.get(i5)).e;
                        bArr6.getClass();
                        int length = bArr6.length;
                        System.arraycopy(bArr6, 0, bArr5, i4, length);
                        i4 += length;
                    }
                    os3Var = new os3(os3Var3.b, os3Var3.c, os3Var3.d, bArr5);
                }
                int i6 = 0;
                while (true) {
                    if (i6 >= list.size()) {
                        os3Var = (os3) list.get(0);
                        break;
                    }
                    os3 os3Var5 = (os3) list.get(i6);
                    byte[] bArr7 = os3Var5.e;
                    bArr7.getClass();
                    h09 b2 = vze.b(bArr7);
                    if ((b2 == null ? (short) -1 : b2.a) == 1) {
                        os3Var = os3Var5;
                        break;
                    }
                    i6++;
                }
            } else {
                os3Var = (os3) list.get(0);
            }
            byte[] bArr8 = os3Var.e;
            bArr8.getClass();
            UUID uuid2 = o61.f;
            if (uuid2.equals(uuid)) {
                byte[] c = vze.c(uuid, bArr8);
                if (c != null) {
                    bArr8 = c;
                }
                n08 n08Var = new n08(bArr8);
                int o = n08Var.o();
                short q = n08Var.q();
                short q2 = n08Var.q();
                if (q == 1 && q2 == 1) {
                    short q3 = n08Var.q();
                    Charset charset = StandardCharsets.UTF_16LE;
                    String y = n08Var.y(q3, charset);
                    if (!y.contains("<LA_URL>")) {
                        int indexOf = y.indexOf("</DATA>");
                        if (indexOf == -1) {
                            rid.f("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
                        }
                        String str3 = y.substring(0, indexOf) + "<LA_URL>https://x</LA_URL>" + y.substring(indexOf);
                        int i7 = o + 52;
                        ByteBuffer allocate = ByteBuffer.allocate(i7);
                        allocate.order(ByteOrder.LITTLE_ENDIAN);
                        allocate.putInt(i7);
                        allocate.putShort(q);
                        allocate.putShort(q2);
                        allocate.putShort((short) (str3.length() << 1));
                        allocate.put(str3.getBytes(charset));
                        bArr8 = allocate.array();
                    }
                } else {
                    rid.e("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
                }
                bArr8 = vze.a(uuid2, null, bArr8);
            }
            int i8 = Build.VERSION.SDK_INT;
            if (i8 < 27 && Objects.equals(uuid, o61.d) && (b = vze.b(bArr8)) != null) {
                bArr8 = vze.a(o61.c, (UUID[]) b.d, b.b);
            }
            HashSet hashSet = ev6.a;
            if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
                String str4 = Build.MODEL;
                if (!"AFTB".equals(str4)) {
                    if (!"AFTS".equals(str4)) {
                        if (!"AFTM".equals(str4)) {
                        }
                    }
                }
                bArr3 = vze.c(uuid, bArr8);
            }
            bArr3 = bArr8;
            String str5 = os3Var.d;
            str = (i8 < 26 && o61.d.equals(uuid) && ("video/mp4".equals(str5) || "audio/mp4".equals(str5))) ? "cenc" : str5;
            bArr2 = bArr3;
            os3Var2 = os3Var;
        } else {
            bArr2 = null;
            str = null;
        }
        MediaDrm mediaDrm = this.b;
        MediaDrm.KeyRequest keyRequest = mediaDrm.getKeyRequest(bArr, bArr2, str, i, hashMap);
        byte[] data = keyRequest.getData();
        if (o61.d.equals(uuid) && Build.VERSION.SDK_INT < 27) {
            data = ifc.r(data).replace('+', '-').replace('/', '_').getBytes(StandardCharsets.UTF_8);
        }
        String defaultUrl = keyRequest.getDefaultUrl();
        if (!"<LA_URL>https://x</LA_URL>".equals(defaultUrl)) {
            if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(defaultUrl)) {
                String propertyString = mediaDrm.getPropertyString("version");
                if (!Objects.equals(propertyString, "1.2")) {
                }
            }
            if (TextUtils.isEmpty(defaultUrl) && os3Var2 != null) {
                str2 = os3Var2.c;
                if (!TextUtils.isEmpty(str2)) {
                    defaultUrl = str2;
                }
            }
            keyRequest.getRequestType();
            return new f74(defaultUrl, data);
        }
        defaultUrl = "";
        if (TextUtils.isEmpty(defaultUrl)) {
            str2 = os3Var2.c;
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        keyRequest.getRequestType();
        return new f74(defaultUrl, data);
    }

    @Override // h74
    public final int u() {
        return 2;
    }

    @Override // h74
    public final void w(byte[] bArr, ti8 ti8Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                y00.x(this.b, bArr, ti8Var);
            } catch (UnsupportedOperationException unused) {
                rid.f("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // h74
    public final boolean x(String str, byte[] bArr) {
        MediaCrypto mediaCrypto;
        boolean equals;
        int i = Build.VERSION.SDK_INT;
        UUID uuid = this.a;
        if (i >= 31) {
            boolean equals2 = uuid.equals(o61.e);
            MediaDrm mediaDrm = this.b;
            if (equals2) {
                if (i < 37) {
                    String propertyString = mediaDrm.getPropertyString("version");
                    if (propertyString.startsWith("v5.") || propertyString.startsWith("14.") || propertyString.startsWith("15.") || propertyString.startsWith("16.0")) {
                        equals = false;
                    }
                }
                equals = true;
            } else {
                equals = uuid.equals(o61.d);
            }
            if (equals) {
                return y00.q(mediaDrm, str, mediaDrm.getSecurityLevel(bArr));
            }
        }
        MediaCrypto mediaCrypto2 = null;
        try {
            try {
                mediaCrypto = new MediaCrypto((i >= 27 || !Objects.equals(uuid, o61.d)) ? uuid : o61.c, bArr);
            } catch (Throwable th) {
                th = th;
            }
        } catch (MediaCryptoException unused) {
        }
        try {
            boolean requiresSecureDecoderComponent = mediaCrypto.requiresSecureDecoderComponent(str);
            mediaCrypto.release();
            return requiresSecureDecoderComponent;
        } catch (MediaCryptoException unused2) {
            mediaCrypto2 = mediaCrypto;
            boolean z = !uuid.equals(o61.d);
            if (mediaCrypto2 != null) {
                mediaCrypto2.release();
            }
            return z;
        } catch (Throwable th2) {
            th = th2;
            mediaCrypto2 = mediaCrypto;
            if (mediaCrypto2 != null) {
                mediaCrypto2.release();
            }
            throw th;
        }
    }
}
