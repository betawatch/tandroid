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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rv4 implements c94 {
    public static final lm4 d = new lm4((byte) 17);
    public final UUID a;
    public final MediaDrm b;
    public int c;

    public rv4(UUID uuid) {
        uuid.getClass();
        UUID uuid2 = a71.c;
        o7f.e("Use C.CLEARKEY_UUID instead", !uuid2.equals(uuid));
        this.a = uuid;
        MediaDrm mediaDrm = new MediaDrm((Build.VERSION.SDK_INT >= 27 || !uuid.equals(a71.d)) ? uuid : uuid2);
        this.b = mediaDrm;
        this.c = 1;
        if (a71.e.equals(uuid)) {
            HashSet hashSet = oz6.a;
            if ("ASUS_Z00AD".equals(Build.MODEL)) {
                mediaDrm.setPropertyString("securityLevel", "L3");
            }
        }
    }

    @Override // c94
    public final Map c(byte[] bArr) {
        return this.b.queryKeyStatus(bArr);
    }

    @Override // c94
    public final b94 e() {
        MediaDrm.ProvisionRequest provisionRequest = this.b.getProvisionRequest();
        return new b94(provisionRequest.getDefaultUrl(), provisionRequest.getData());
    }

    @Override // c94
    public final pv4 f(byte[] bArr) {
        int i = Build.VERSION.SDK_INT;
        UUID uuid = this.a;
        if (i < 27 && Objects.equals(uuid, a71.d)) {
            uuid = a71.c;
        }
        return new pv4(uuid, bArr);
    }

    @Override // c94
    public final byte[] j() {
        return this.b.openSession();
    }

    @Override // c94
    public final void k(final pd3 pd3Var) {
        this.b.setOnEventListener(new MediaDrm.OnEventListener(this) { // from class: qv4
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                d1 d1Var = ((sd3) pd3Var.b).N;
                d1Var.getClass();
                d1Var.obtainMessage(i, bArr).sendToTarget();
            }
        });
    }

    @Override // c94
    public final void m(byte[] bArr, byte[] bArr2) {
        this.b.restoreKeys(bArr, bArr2);
    }

    @Override // c94
    public final void o(byte[] bArr) {
        this.b.closeSession(bArr);
    }

    @Override // c94
    public final byte[] r(byte[] bArr, byte[] bArr2) {
        if (a71.d.equals(this.a) && Build.VERSION.SDK_INT < 27) {
            try {
                JSONObject jSONObject = new JSONObject(smc.r(bArr2));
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
                nqd.d("ClearKeyUtil", "Failed to adjust response data: ".concat(smc.r(bArr2)), e);
            }
        }
        return this.b.provideKeyResponse(bArr, bArr2);
    }

    @Override // c94
    public final synchronized void release() {
        int i = this.c - 1;
        this.c = i;
        if (i == 0) {
            this.b.release();
        }
    }

    @Override // c94
    public final void s(byte[] bArr) {
        this.b.provideProvisionResponse(bArr);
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
    @Override // c94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a94 u(byte[] bArr, List list, int i, HashMap hashMap) {
        byte[] bArr2;
        String str;
        String str2;
        gu3 gu3Var;
        byte[] bArr3;
        a79 b;
        UUID uuid = this.a;
        gu3 gu3Var2 = null;
        if (list != null) {
            if (a71.e.equals(uuid)) {
                if (Build.VERSION.SDK_INT >= 28 && list.size() > 1) {
                    gu3 gu3Var3 = (gu3) list.get(0);
                    int i2 = 0;
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        gu3 gu3Var4 = (gu3) list.get(i3);
                        byte[] bArr4 = gu3Var4.e;
                        bArr4.getClass();
                        if (Objects.equals(gu3Var4.d, gu3Var3.d) && Objects.equals(gu3Var4.c, gu3Var3.c) && i8f.b(bArr4) != null) {
                            i2 += bArr4.length;
                        }
                    }
                    byte[] bArr5 = new byte[i2];
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        byte[] bArr6 = ((gu3) list.get(i5)).e;
                        bArr6.getClass();
                        int length = bArr6.length;
                        System.arraycopy(bArr6, 0, bArr5, i4, length);
                        i4 += length;
                    }
                    gu3Var = new gu3(gu3Var3.b, gu3Var3.c, gu3Var3.d, bArr5);
                }
                int i6 = 0;
                while (true) {
                    if (i6 >= list.size()) {
                        gu3Var = (gu3) list.get(0);
                        break;
                    }
                    gu3 gu3Var5 = (gu3) list.get(i6);
                    byte[] bArr7 = gu3Var5.e;
                    bArr7.getClass();
                    a79 b2 = i8f.b(bArr7);
                    if ((b2 == null ? (short) -1 : b2.a) == 1) {
                        gu3Var = gu3Var5;
                        break;
                    }
                    i6++;
                }
            } else {
                gu3Var = (gu3) list.get(0);
            }
            byte[] bArr8 = gu3Var.e;
            bArr8.getClass();
            UUID uuid2 = a71.f;
            if (uuid2.equals(uuid)) {
                byte[] c = i8f.c(uuid, bArr8);
                if (c != null) {
                    bArr8 = c;
                }
                v68 v68Var = new v68(bArr8);
                int o = v68Var.o();
                short q = v68Var.q();
                short q2 = v68Var.q();
                if (q == 1 && q2 == 1) {
                    short q3 = v68Var.q();
                    Charset charset = StandardCharsets.UTF_16LE;
                    String y = v68Var.y(q3, charset);
                    if (!y.contains("<LA_URL>")) {
                        int indexOf = y.indexOf("</DATA>");
                        if (indexOf == -1) {
                            nqd.f("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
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
                    nqd.e("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
                }
                bArr8 = i8f.a(uuid2, null, bArr8);
            }
            int i8 = Build.VERSION.SDK_INT;
            if (i8 < 27 && Objects.equals(uuid, a71.d) && (b = i8f.b(bArr8)) != null) {
                bArr8 = i8f.a(a71.c, (UUID[]) b.d, b.b);
            }
            HashSet hashSet = oz6.a;
            if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
                String str4 = Build.MODEL;
                if (!"AFTB".equals(str4)) {
                    if (!"AFTS".equals(str4)) {
                        if (!"AFTM".equals(str4)) {
                        }
                    }
                }
                bArr3 = i8f.c(uuid, bArr8);
            }
            bArr3 = bArr8;
            String str5 = gu3Var.d;
            str = (i8 < 26 && a71.d.equals(uuid) && ("video/mp4".equals(str5) || "audio/mp4".equals(str5))) ? "cenc" : str5;
            bArr2 = bArr3;
            gu3Var2 = gu3Var;
        } else {
            bArr2 = null;
            str = null;
        }
        MediaDrm mediaDrm = this.b;
        MediaDrm.KeyRequest keyRequest = mediaDrm.getKeyRequest(bArr, bArr2, str, i, hashMap);
        byte[] data = keyRequest.getData();
        if (a71.d.equals(uuid) && Build.VERSION.SDK_INT < 27) {
            data = smc.r(data).replace('+', '-').replace('/', '_').getBytes(StandardCharsets.UTF_8);
        }
        String defaultUrl = keyRequest.getDefaultUrl();
        if (!"<LA_URL>https://x</LA_URL>".equals(defaultUrl)) {
            if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(defaultUrl)) {
                String propertyString = mediaDrm.getPropertyString("version");
                if (!Objects.equals(propertyString, "1.2")) {
                }
            }
            if (TextUtils.isEmpty(defaultUrl) && gu3Var2 != null) {
                str2 = gu3Var2.c;
                if (!TextUtils.isEmpty(str2)) {
                    defaultUrl = str2;
                }
            }
            keyRequest.getRequestType();
            return new a94(defaultUrl, data);
        }
        defaultUrl = "";
        if (TextUtils.isEmpty(defaultUrl)) {
            str2 = gu3Var2.c;
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        keyRequest.getRequestType();
        return new a94(defaultUrl, data);
    }

    @Override // c94
    public final int v() {
        return 2;
    }

    @Override // c94
    public final void w(byte[] bArr, fp8 fp8Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                fz.z(this.b, bArr, fp8Var);
            } catch (UnsupportedOperationException unused) {
                nqd.f("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // c94
    public final boolean x(String str, byte[] bArr) {
        MediaCrypto mediaCrypto;
        boolean equals;
        int i = Build.VERSION.SDK_INT;
        UUID uuid = this.a;
        if (i >= 31) {
            boolean equals2 = uuid.equals(a71.e);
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
                equals = uuid.equals(a71.d);
            }
            if (equals) {
                return fz.s(mediaDrm, str, mediaDrm.getSecurityLevel(bArr));
            }
        }
        MediaCrypto mediaCrypto2 = null;
        try {
            try {
                mediaCrypto = new MediaCrypto((i >= 27 || !Objects.equals(uuid, a71.d)) ? uuid : a71.c, bArr);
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
            boolean z = !uuid.equals(a71.d);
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
