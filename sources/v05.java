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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class v05 implements gd4 {
    public static final hr4 d = new hr4((byte) 21);
    public final UUID a;
    public final MediaDrm b;
    public int c;

    public v05(UUID uuid) {
        uuid.getClass();
        UUID uuid2 = p81.c;
        tjf.e("Use C.CLEARKEY_UUID instead", !uuid2.equals(uuid));
        this.a = uuid;
        MediaDrm mediaDrm = new MediaDrm((Build.VERSION.SDK_INT >= 27 || !uuid.equals(p81.d)) ? uuid : uuid2);
        this.b = mediaDrm;
        this.c = 1;
        if (p81.e.equals(uuid)) {
            HashSet hashSet = e67.a;
            if ("ASUS_Z00AD".equals(Build.MODEL)) {
                mediaDrm.setPropertyString("securityLevel", "L3");
            }
        }
    }

    @Override // gd4
    public final int B() {
        return 2;
    }

    @Override // gd4
    public final void C(byte[] bArr, jw8 jw8Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                m00.z(this.b, bArr, jw8Var);
            } catch (UnsupportedOperationException unused) {
                b2e.g("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // gd4
    public final boolean J(String str, byte[] bArr) {
        MediaCrypto mediaCrypto;
        boolean equals;
        int i = Build.VERSION.SDK_INT;
        UUID uuid = this.a;
        if (i >= 31) {
            boolean equals2 = uuid.equals(p81.e);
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
                equals = uuid.equals(p81.d);
            }
            if (equals) {
                return m00.s(mediaDrm, str, mediaDrm.getSecurityLevel(bArr));
            }
        }
        MediaCrypto mediaCrypto2 = null;
        try {
            try {
                mediaCrypto = new MediaCrypto((i >= 27 || !Objects.equals(uuid, p81.d)) ? uuid : p81.c, bArr);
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
            boolean z = !uuid.equals(p81.d);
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

    @Override // gd4
    public final Map a(byte[] bArr) {
        return this.b.queryKeyStatus(bArr);
    }

    @Override // gd4
    public final fd4 c() {
        MediaDrm.ProvisionRequest provisionRequest = this.b.getProvisionRequest();
        return new fd4(provisionRequest.getDefaultUrl(), provisionRequest.getData());
    }

    @Override // gd4
    public final void e(final bw6 bw6Var) {
        this.b.setOnEventListener(new MediaDrm.OnEventListener(this) { // from class: u05
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                c1 c1Var = ((jg3) bw6Var.a).Q;
                c1Var.getClass();
                c1Var.obtainMessage(i, bArr).sendToTarget();
            }
        });
    }

    @Override // gd4
    public final t05 g(byte[] bArr) {
        int i = Build.VERSION.SDK_INT;
        UUID uuid = this.a;
        if (i < 27 && Objects.equals(uuid, p81.d)) {
            uuid = p81.c;
        }
        return new t05(uuid, bArr);
    }

    @Override // gd4
    public final byte[] l() {
        return this.b.openSession();
    }

    @Override // gd4
    public final void n(byte[] bArr, byte[] bArr2) {
        this.b.restoreKeys(bArr, bArr2);
    }

    @Override // gd4
    public final void p(byte[] bArr) {
        this.b.closeSession(bArr);
    }

    @Override // gd4
    public final byte[] r(byte[] bArr, byte[] bArr2) {
        if (p81.d.equals(this.a) && Build.VERSION.SDK_INT < 27) {
            try {
                JSONObject jSONObject = new JSONObject(swc.t(bArr2));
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
                b2e.e("ClearKeyUtil", "Failed to adjust response data: ".concat(swc.t(bArr2)), e);
            }
        }
        return this.b.provideKeyResponse(bArr, bArr2);
    }

    @Override // gd4
    public final synchronized void release() {
        int i = this.c - 1;
        this.c = i;
        if (i == 0) {
            this.b.release();
        }
    }

    @Override // gd4
    public final void t(byte[] bArr) {
        this.b.provideProvisionResponse(bArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x01a0, code lost:
    
        if ("AFTT".equals(r5) == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x01a6, code lost:
    
        if (r5 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0237, code lost:
    
        if (j$.util.Objects.equals(r3, "aidl-1") == false) goto L103;
     */
    /* JADX WARN: Removed duplicated region for block: B:73:0x024a  */
    @Override // gd4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ed4 x(byte[] bArr, List list, int i, HashMap hashMap) {
        byte[] bArr2;
        String str;
        String str2;
        ay3 ay3Var;
        byte[] bArr3;
        le9 b;
        UUID uuid = this.a;
        ay3 ay3Var2 = null;
        if (list != null) {
            if (p81.e.equals(uuid)) {
                if (Build.VERSION.SDK_INT >= 28 && list.size() > 1) {
                    ay3 ay3Var3 = (ay3) list.get(0);
                    int i2 = 0;
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        ay3 ay3Var4 = (ay3) list.get(i3);
                        byte[] bArr4 = ay3Var4.e;
                        bArr4.getClass();
                        if (Objects.equals(ay3Var4.d, ay3Var3.d) && Objects.equals(ay3Var4.c, ay3Var3.c) && lkf.b(bArr4) != null) {
                            i2 += bArr4.length;
                        }
                    }
                    byte[] bArr5 = new byte[i2];
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        byte[] bArr6 = ((ay3) list.get(i5)).e;
                        bArr6.getClass();
                        int length = bArr6.length;
                        System.arraycopy(bArr6, 0, bArr5, i4, length);
                        i4 += length;
                    }
                    ay3Var = new ay3(ay3Var3.b, ay3Var3.c, ay3Var3.d, bArr5);
                }
                int i6 = 0;
                while (true) {
                    if (i6 >= list.size()) {
                        ay3Var = (ay3) list.get(0);
                        break;
                    }
                    ay3 ay3Var5 = (ay3) list.get(i6);
                    byte[] bArr7 = ay3Var5.e;
                    bArr7.getClass();
                    le9 b2 = lkf.b(bArr7);
                    if ((b2 == null ? (short) -1 : b2.a) == 1) {
                        ay3Var = ay3Var5;
                        break;
                    }
                    i6++;
                }
            } else {
                ay3Var = (ay3) list.get(0);
            }
            byte[] bArr8 = ay3Var.e;
            bArr8.getClass();
            UUID uuid2 = p81.f;
            if (uuid2.equals(uuid)) {
                byte[] c = lkf.c(uuid, bArr8);
                if (c != null) {
                    bArr8 = c;
                }
                yd8 yd8Var = new yd8(bArr8);
                int o = yd8Var.o();
                short q = yd8Var.q();
                short q2 = yd8Var.q();
                if (q == 1 && q2 == 1) {
                    short q3 = yd8Var.q();
                    Charset charset = StandardCharsets.UTF_16LE;
                    String y = yd8Var.y(q3, charset);
                    if (!y.contains("<LA_URL>")) {
                        int indexOf = y.indexOf("</DATA>");
                        if (indexOf == -1) {
                            b2e.g("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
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
                    b2e.f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
                }
                bArr8 = lkf.a(uuid2, null, bArr8);
            }
            int i8 = Build.VERSION.SDK_INT;
            if (i8 < 27 && Objects.equals(uuid, p81.d) && (b = lkf.b(bArr8)) != null) {
                bArr8 = lkf.a(p81.c, (UUID[]) b.d, (byte[]) b.b);
            }
            HashSet hashSet = e67.a;
            if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
                String str4 = Build.MODEL;
                if (!"AFTB".equals(str4)) {
                    if (!"AFTS".equals(str4)) {
                        if (!"AFTM".equals(str4)) {
                        }
                    }
                }
                bArr3 = lkf.c(uuid, bArr8);
            }
            bArr3 = bArr8;
            String str5 = ay3Var.d;
            str = (i8 < 26 && p81.d.equals(uuid) && ("video/mp4".equals(str5) || "audio/mp4".equals(str5))) ? "cenc" : str5;
            bArr2 = bArr3;
            ay3Var2 = ay3Var;
        } else {
            bArr2 = null;
            str = null;
        }
        MediaDrm mediaDrm = this.b;
        MediaDrm.KeyRequest keyRequest = mediaDrm.getKeyRequest(bArr, bArr2, str, i, hashMap);
        byte[] data = keyRequest.getData();
        if (p81.d.equals(uuid) && Build.VERSION.SDK_INT < 27) {
            data = swc.t(data).replace('+', '-').replace('/', '_').getBytes(StandardCharsets.UTF_8);
        }
        String defaultUrl = keyRequest.getDefaultUrl();
        if (!"<LA_URL>https://x</LA_URL>".equals(defaultUrl)) {
            if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(defaultUrl)) {
                String propertyString = mediaDrm.getPropertyString("version");
                if (!Objects.equals(propertyString, "1.2")) {
                }
            }
            if (TextUtils.isEmpty(defaultUrl) && ay3Var2 != null) {
                str2 = ay3Var2.c;
                if (!TextUtils.isEmpty(str2)) {
                    defaultUrl = str2;
                }
            }
            keyRequest.getRequestType();
            return new ed4(defaultUrl, data);
        }
        defaultUrl = "";
        if (TextUtils.isEmpty(defaultUrl)) {
            str2 = ay3Var2.c;
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        keyRequest.getRequestType();
        return new ed4(defaultUrl, data);
    }
}
