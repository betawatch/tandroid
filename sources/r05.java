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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class r05 implements bd4 {
    public static final ar4 d = new ar4((byte) 20);
    public final UUID a;
    public final MediaDrm b;
    public int c;

    public r05(UUID uuid) {
        uuid.getClass();
        UUID uuid2 = l81.c;
        i4h.e("Use C.CLEARKEY_UUID instead", !uuid2.equals(uuid));
        this.a = uuid;
        MediaDrm mediaDrm = new MediaDrm((Build.VERSION.SDK_INT >= 27 || !uuid.equals(l81.d)) ? uuid : uuid2);
        this.b = mediaDrm;
        this.c = 1;
        if (l81.e.equals(uuid)) {
            HashSet hashSet = m67.a;
            if ("ASUS_Z00AD".equals(Build.MODEL)) {
                mediaDrm.setPropertyString("securityLevel", "L3");
            }
        }
    }

    @Override // bd4
    public final void C(byte[] bArr, ex8 ex8Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                k00.z(this.b, bArr, ex8Var);
            } catch (UnsupportedOperationException unused) {
                rmf.g("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // bd4
    public final boolean D(String str, byte[] bArr) {
        MediaCrypto mediaCrypto;
        boolean equals;
        int i = Build.VERSION.SDK_INT;
        UUID uuid = this.a;
        if (i >= 31) {
            boolean equals2 = uuid.equals(l81.e);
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
                equals = uuid.equals(l81.d);
            }
            if (equals) {
                return k00.s(mediaDrm, str, mediaDrm.getSecurityLevel(bArr));
            }
        }
        MediaCrypto mediaCrypto2 = null;
        try {
            try {
                mediaCrypto = new MediaCrypto((i >= 27 || !Objects.equals(uuid, l81.d)) ? uuid : l81.c, bArr);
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
            boolean z = !uuid.equals(l81.d);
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

    @Override // bd4
    public final Map a(byte[] bArr) {
        return this.b.queryKeyStatus(bArr);
    }

    @Override // bd4
    public final ad4 c() {
        MediaDrm.ProvisionRequest provisionRequest = this.b.getProvisionRequest();
        return new ad4(provisionRequest.getDefaultUrl(), provisionRequest.getData());
    }

    @Override // bd4
    public final p05 f(byte[] bArr) {
        int i = Build.VERSION.SDK_INT;
        UUID uuid = this.a;
        if (i < 27 && Objects.equals(uuid, l81.d)) {
            uuid = l81.c;
        }
        return new p05(uuid, bArr);
    }

    @Override // bd4
    public final byte[] g() {
        return this.b.openSession();
    }

    @Override // bd4
    public final void k(byte[] bArr, byte[] bArr2) {
        this.b.restoreKeys(bArr, bArr2);
    }

    @Override // bd4
    public final void p(byte[] bArr) {
        this.b.closeSession(bArr);
    }

    @Override // bd4
    public final synchronized void release() {
        int i = this.c - 1;
        this.c = i;
        if (i == 0) {
            this.b.release();
        }
    }

    @Override // bd4
    public final void s(final mgf mgfVar) {
        this.b.setOnEventListener(new MediaDrm.OnEventListener(this) { // from class: q05
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                c1 c1Var = ((dg3) mgfVar.b).Q;
                c1Var.getClass();
                c1Var.obtainMessage(i, bArr).sendToTarget();
            }
        });
    }

    @Override // bd4
    public final byte[] t(byte[] bArr, byte[] bArr2) {
        if (l81.d.equals(this.a) && Build.VERSION.SDK_INT < 27) {
            try {
                JSONObject jSONObject = new JSONObject(ghe.t(bArr2));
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
                rmf.e("ClearKeyUtil", "Failed to adjust response data: ".concat(ghe.t(bArr2)), e);
            }
        }
        return this.b.provideKeyResponse(bArr, bArr2);
    }

    @Override // bd4
    public final void v(byte[] bArr) {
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
    @Override // bd4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zc4 y(byte[] bArr, List list, int i, HashMap hashMap) {
        byte[] bArr2;
        String str;
        String str2;
        wx3 wx3Var;
        byte[] bArr3;
        hf9 b;
        UUID uuid = this.a;
        wx3 wx3Var2 = null;
        if (list != null) {
            if (l81.e.equals(uuid)) {
                if (Build.VERSION.SDK_INT >= 28 && list.size() > 1) {
                    wx3 wx3Var3 = (wx3) list.get(0);
                    int i2 = 0;
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        wx3 wx3Var4 = (wx3) list.get(i3);
                        byte[] bArr4 = wx3Var4.e;
                        bArr4.getClass();
                        if (Objects.equals(wx3Var4.d, wx3Var3.d) && Objects.equals(wx3Var4.c, wx3Var3.c) && a5h.b(bArr4) != null) {
                            i2 += bArr4.length;
                        }
                    }
                    byte[] bArr5 = new byte[i2];
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        byte[] bArr6 = ((wx3) list.get(i5)).e;
                        bArr6.getClass();
                        int length = bArr6.length;
                        System.arraycopy(bArr6, 0, bArr5, i4, length);
                        i4 += length;
                    }
                    wx3Var = new wx3(wx3Var3.b, wx3Var3.c, wx3Var3.d, bArr5);
                }
                int i6 = 0;
                while (true) {
                    if (i6 >= list.size()) {
                        wx3Var = (wx3) list.get(0);
                        break;
                    }
                    wx3 wx3Var5 = (wx3) list.get(i6);
                    byte[] bArr7 = wx3Var5.e;
                    bArr7.getClass();
                    hf9 b2 = a5h.b(bArr7);
                    if ((b2 == null ? (short) -1 : b2.a) == 1) {
                        wx3Var = wx3Var5;
                        break;
                    }
                    i6++;
                }
            } else {
                wx3Var = (wx3) list.get(0);
            }
            byte[] bArr8 = wx3Var.e;
            bArr8.getClass();
            UUID uuid2 = l81.f;
            if (uuid2.equals(uuid)) {
                byte[] c = a5h.c(uuid, bArr8);
                if (c != null) {
                    bArr8 = c;
                }
                te8 te8Var = new te8(bArr8);
                int o = te8Var.o();
                short q = te8Var.q();
                short q2 = te8Var.q();
                if (q == 1 && q2 == 1) {
                    short q3 = te8Var.q();
                    Charset charset = StandardCharsets.UTF_16LE;
                    String y = te8Var.y(q3, charset);
                    if (!y.contains("<LA_URL>")) {
                        int indexOf = y.indexOf("</DATA>");
                        if (indexOf == -1) {
                            rmf.g("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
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
                    rmf.f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
                }
                bArr8 = a5h.a(uuid2, null, bArr8);
            }
            int i8 = Build.VERSION.SDK_INT;
            if (i8 < 27 && Objects.equals(uuid, l81.d) && (b = a5h.b(bArr8)) != null) {
                bArr8 = a5h.a(l81.c, (UUID[]) b.d, (byte[]) b.b);
            }
            HashSet hashSet = m67.a;
            if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
                String str4 = Build.MODEL;
                if (!"AFTB".equals(str4)) {
                    if (!"AFTS".equals(str4)) {
                        if (!"AFTM".equals(str4)) {
                        }
                    }
                }
                bArr3 = a5h.c(uuid, bArr8);
            }
            bArr3 = bArr8;
            String str5 = wx3Var.d;
            str = (i8 < 26 && l81.d.equals(uuid) && ("video/mp4".equals(str5) || "audio/mp4".equals(str5))) ? "cenc" : str5;
            bArr2 = bArr3;
            wx3Var2 = wx3Var;
        } else {
            bArr2 = null;
            str = null;
        }
        MediaDrm mediaDrm = this.b;
        MediaDrm.KeyRequest keyRequest = mediaDrm.getKeyRequest(bArr, bArr2, str, i, hashMap);
        byte[] data = keyRequest.getData();
        if (l81.d.equals(uuid) && Build.VERSION.SDK_INT < 27) {
            data = ghe.t(data).replace('+', '-').replace('/', '_').getBytes(StandardCharsets.UTF_8);
        }
        String defaultUrl = keyRequest.getDefaultUrl();
        if (!"<LA_URL>https://x</LA_URL>".equals(defaultUrl)) {
            if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(defaultUrl)) {
                String propertyString = mediaDrm.getPropertyString("version");
                if (!Objects.equals(propertyString, "1.2")) {
                }
            }
            if (TextUtils.isEmpty(defaultUrl) && wx3Var2 != null) {
                str2 = wx3Var2.c;
                if (!TextUtils.isEmpty(str2)) {
                    defaultUrl = str2;
                }
            }
            keyRequest.getRequestType();
            return new zc4(defaultUrl, data);
        }
        defaultUrl = "";
        if (TextUtils.isEmpty(defaultUrl)) {
            str2 = wx3Var2.c;
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        keyRequest.getRequestType();
        return new zc4(defaultUrl, data);
    }

    @Override // bd4
    public final int z() {
        return 2;
    }
}
