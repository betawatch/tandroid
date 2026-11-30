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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ss4 implements o64 {
    public static final oj4 d = new oj4((byte) 17);
    public final UUID a;
    public final MediaDrm b;
    public int c;

    public ss4(UUID uuid) {
        uuid.getClass();
        UUID uuid2 = p51.c;
        u0f.e("Use C.CLEARKEY_UUID instead", !uuid2.equals(uuid));
        this.a = uuid;
        MediaDrm mediaDrm = new MediaDrm((Build.VERSION.SDK_INT >= 27 || !uuid.equals(p51.d)) ? uuid : uuid2);
        this.b = mediaDrm;
        this.c = 1;
        if (p51.e.equals(uuid)) {
            HashSet hashSet = mv6.a;
            if ("ASUS_Z00AD".equals(Build.MODEL)) {
                mediaDrm.setPropertyString("securityLevel", "L3");
            }
        }
    }

    @Override // o64
    public final Map b(byte[] bArr) {
        return this.b.queryKeyStatus(bArr);
    }

    @Override // o64
    public final n64 d() {
        MediaDrm.ProvisionRequest provisionRequest = this.b.getProvisionRequest();
        return new n64(provisionRequest.getDefaultUrl(), provisionRequest.getData());
    }

    @Override // o64
    public final qs4 g(byte[] bArr) {
        int i = Build.VERSION.SDK_INT;
        UUID uuid = this.a;
        if (i < 27 && Objects.equals(uuid, p51.d)) {
            uuid = p51.c;
        }
        return new qs4(uuid, bArr);
    }

    @Override // o64
    public final byte[] h() {
        return this.b.openSession();
    }

    @Override // o64
    public final void i(byte[] bArr, byte[] bArr2) {
        this.b.restoreKeys(bArr, bArr2);
    }

    @Override // o64
    public final void k(byte[] bArr) {
        this.b.closeSession(bArr);
    }

    @Override // o64
    public final byte[] l(byte[] bArr, byte[] bArr2) {
        if (p51.d.equals(this.a) && Build.VERSION.SDK_INT < 27) {
            try {
                JSONObject jSONObject = new JSONObject(egc.r(bArr2));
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
                xjd.d("ClearKeyUtil", "Failed to adjust response data: ".concat(egc.r(bArr2)), e);
            }
        }
        return this.b.provideKeyResponse(bArr, bArr2);
    }

    @Override // o64
    public final void m(final o15 o15Var) {
        this.b.setOnEventListener(new MediaDrm.OnEventListener(this) { // from class: rs4
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                d1 d1Var = ((ib3) o15Var.a).N;
                d1Var.getClass();
                d1Var.obtainMessage(i, bArr).sendToTarget();
            }
        });
    }

    @Override // o64
    public final void o(byte[] bArr) {
        this.b.provideProvisionResponse(bArr);
    }

    @Override // o64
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
    @Override // o64
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m64 s(byte[] bArr, List list, int i, HashMap hashMap) {
        byte[] bArr2;
        String str;
        String str2;
        tr3 tr3Var;
        byte[] bArr3;
        i19 b;
        UUID uuid = this.a;
        tr3 tr3Var2 = null;
        if (list != null) {
            if (p51.e.equals(uuid)) {
                if (Build.VERSION.SDK_INT >= 28 && list.size() > 1) {
                    tr3 tr3Var3 = (tr3) list.get(0);
                    int i2 = 0;
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        tr3 tr3Var4 = (tr3) list.get(i3);
                        byte[] bArr4 = tr3Var4.e;
                        bArr4.getClass();
                        if (Objects.equals(tr3Var4.d, tr3Var3.d) && Objects.equals(tr3Var4.c, tr3Var3.c) && o1f.b(bArr4) != null) {
                            i2 += bArr4.length;
                        }
                    }
                    byte[] bArr5 = new byte[i2];
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        byte[] bArr6 = ((tr3) list.get(i5)).e;
                        bArr6.getClass();
                        int length = bArr6.length;
                        System.arraycopy(bArr6, 0, bArr5, i4, length);
                        i4 += length;
                    }
                    tr3Var = new tr3(tr3Var3.b, tr3Var3.c, tr3Var3.d, bArr5);
                }
                int i6 = 0;
                while (true) {
                    if (i6 >= list.size()) {
                        tr3Var = (tr3) list.get(0);
                        break;
                    }
                    tr3 tr3Var5 = (tr3) list.get(i6);
                    byte[] bArr7 = tr3Var5.e;
                    bArr7.getClass();
                    i19 b2 = o1f.b(bArr7);
                    if ((b2 == null ? (short) -1 : b2.a) == 1) {
                        tr3Var = tr3Var5;
                        break;
                    }
                    i6++;
                }
            } else {
                tr3Var = (tr3) list.get(0);
            }
            byte[] bArr8 = tr3Var.e;
            bArr8.getClass();
            UUID uuid2 = p51.f;
            if (uuid2.equals(uuid)) {
                byte[] c = o1f.c(uuid, bArr8);
                if (c != null) {
                    bArr8 = c;
                }
                i18 i18Var = new i18(bArr8);
                int o = i18Var.o();
                short q = i18Var.q();
                short q2 = i18Var.q();
                if (q == 1 && q2 == 1) {
                    short q3 = i18Var.q();
                    Charset charset = StandardCharsets.UTF_16LE;
                    String y = i18Var.y(q3, charset);
                    if (!y.contains("<LA_URL>")) {
                        int indexOf = y.indexOf("</DATA>");
                        if (indexOf == -1) {
                            xjd.f("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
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
                    xjd.e("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
                }
                bArr8 = o1f.a(uuid2, null, bArr8);
            }
            int i8 = Build.VERSION.SDK_INT;
            if (i8 < 27 && Objects.equals(uuid, p51.d) && (b = o1f.b(bArr8)) != null) {
                bArr8 = o1f.a(p51.c, (UUID[]) b.d, b.b);
            }
            HashSet hashSet = mv6.a;
            if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
                String str4 = Build.MODEL;
                if (!"AFTB".equals(str4)) {
                    if (!"AFTS".equals(str4)) {
                        if (!"AFTM".equals(str4)) {
                        }
                    }
                }
                bArr3 = o1f.c(uuid, bArr8);
            }
            bArr3 = bArr8;
            String str5 = tr3Var.d;
            str = (i8 < 26 && p51.d.equals(uuid) && ("video/mp4".equals(str5) || "audio/mp4".equals(str5))) ? "cenc" : str5;
            bArr2 = bArr3;
            tr3Var2 = tr3Var;
        } else {
            bArr2 = null;
            str = null;
        }
        MediaDrm mediaDrm = this.b;
        MediaDrm.KeyRequest keyRequest = mediaDrm.getKeyRequest(bArr, bArr2, str, i, hashMap);
        byte[] data = keyRequest.getData();
        if (p51.d.equals(uuid) && Build.VERSION.SDK_INT < 27) {
            data = egc.r(data).replace('+', '-').replace('/', '_').getBytes(StandardCharsets.UTF_8);
        }
        String defaultUrl = keyRequest.getDefaultUrl();
        if (!"<LA_URL>https://x</LA_URL>".equals(defaultUrl)) {
            if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(defaultUrl)) {
                String propertyString = mediaDrm.getPropertyString("version");
                if (!Objects.equals(propertyString, "1.2")) {
                }
            }
            if (TextUtils.isEmpty(defaultUrl) && tr3Var2 != null) {
                str2 = tr3Var2.c;
                if (!TextUtils.isEmpty(str2)) {
                    defaultUrl = str2;
                }
            }
            keyRequest.getRequestType();
            return new m64(defaultUrl, data);
        }
        defaultUrl = "";
        if (TextUtils.isEmpty(defaultUrl)) {
            str2 = tr3Var2.c;
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        keyRequest.getRequestType();
        return new m64(defaultUrl, data);
    }

    @Override // o64
    public final int t() {
        return 2;
    }

    @Override // o64
    public final void u(byte[] bArr, sj8 sj8Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                yz.x(this.b, bArr, sj8Var);
            } catch (UnsupportedOperationException unused) {
                xjd.f("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // o64
    public final boolean w(String str, byte[] bArr) {
        MediaCrypto mediaCrypto;
        boolean equals;
        int i = Build.VERSION.SDK_INT;
        UUID uuid = this.a;
        if (i >= 31) {
            boolean equals2 = uuid.equals(p51.e);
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
                equals = uuid.equals(p51.d);
            }
            if (equals) {
                return yz.q(mediaDrm, str, mediaDrm.getSecurityLevel(bArr));
            }
        }
        MediaCrypto mediaCrypto2 = null;
        try {
            try {
                mediaCrypto = new MediaCrypto((i >= 27 || !Objects.equals(uuid, p51.d)) ? uuid : p51.c, bArr);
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
            boolean z = !uuid.equals(p51.d);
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
