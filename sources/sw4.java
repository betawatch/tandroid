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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sw4 implements n94 {
    public static final gn4 d = new gn4((byte) 20);
    public final UUID a;
    public final MediaDrm b;
    public int c;

    public sw4(UUID uuid) {
        uuid.getClass();
        UUID uuid2 = i71.c;
        wyh.e("Use C.CLEARKEY_UUID instead", !uuid2.equals(uuid));
        this.a = uuid;
        MediaDrm mediaDrm = new MediaDrm((Build.VERSION.SDK_INT >= 27 || !uuid.equals(i71.d)) ? uuid : uuid2);
        this.b = mediaDrm;
        this.c = 1;
        if (i71.e.equals(uuid)) {
            HashSet hashSet = v07.a;
            if ("ASUS_Z00AD".equals(Build.MODEL)) {
                mediaDrm.setPropertyString("securityLevel", "L3");
            }
        }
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
    @Override // n94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final l94 B0(byte[] bArr, List list, int i, HashMap hashMap) {
        byte[] bArr2;
        String str;
        String str2;
        wu3 wu3Var;
        byte[] bArr3;
        a89 b;
        UUID uuid = this.a;
        wu3 wu3Var2 = null;
        if (list != null) {
            if (i71.e.equals(uuid)) {
                if (Build.VERSION.SDK_INT >= 28 && list.size() > 1) {
                    wu3 wu3Var3 = (wu3) list.get(0);
                    int i2 = 0;
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        wu3 wu3Var4 = (wu3) list.get(i3);
                        byte[] bArr4 = wu3Var4.e;
                        bArr4.getClass();
                        if (Objects.equals(wu3Var4.d, wu3Var3.d) && Objects.equals(wu3Var4.c, wu3Var3.c) && izh.b(bArr4) != null) {
                            i2 += bArr4.length;
                        }
                    }
                    byte[] bArr5 = new byte[i2];
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        byte[] bArr6 = ((wu3) list.get(i5)).e;
                        bArr6.getClass();
                        int length = bArr6.length;
                        System.arraycopy(bArr6, 0, bArr5, i4, length);
                        i4 += length;
                    }
                    wu3Var = new wu3(wu3Var3.b, wu3Var3.c, wu3Var3.d, bArr5);
                }
                int i6 = 0;
                while (true) {
                    if (i6 >= list.size()) {
                        wu3Var = (wu3) list.get(0);
                        break;
                    }
                    wu3 wu3Var5 = (wu3) list.get(i6);
                    byte[] bArr7 = wu3Var5.e;
                    bArr7.getClass();
                    a89 b2 = izh.b(bArr7);
                    if ((b2 == null ? (short) -1 : b2.a) == 1) {
                        wu3Var = wu3Var5;
                        break;
                    }
                    i6++;
                }
            } else {
                wu3Var = (wu3) list.get(0);
            }
            byte[] bArr8 = wu3Var.e;
            bArr8.getClass();
            UUID uuid2 = i71.f;
            if (uuid2.equals(uuid)) {
                byte[] c = izh.c(uuid, bArr8);
                if (c != null) {
                    bArr8 = c;
                }
                r88 r88Var = new r88(bArr8);
                int o = r88Var.o();
                short q = r88Var.q();
                short q2 = r88Var.q();
                if (q == 1 && q2 == 1) {
                    short q3 = r88Var.q();
                    Charset charset = StandardCharsets.UTF_16LE;
                    String y = r88Var.y(q3, charset);
                    if (!y.contains("<LA_URL>")) {
                        int indexOf = y.indexOf("</DATA>");
                        if (indexOf == -1) {
                            tgg.g("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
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
                    tgg.f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
                }
                bArr8 = izh.a(uuid2, null, bArr8);
            }
            int i8 = Build.VERSION.SDK_INT;
            if (i8 < 27 && Objects.equals(uuid, i71.d) && (b = izh.b(bArr8)) != null) {
                bArr8 = izh.a(i71.c, (UUID[]) b.d, (byte[]) b.b);
            }
            HashSet hashSet = v07.a;
            if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
                String str4 = Build.MODEL;
                if (!"AFTB".equals(str4)) {
                    if (!"AFTS".equals(str4)) {
                        if (!"AFTM".equals(str4)) {
                        }
                    }
                }
                bArr3 = izh.c(uuid, bArr8);
            }
            bArr3 = bArr8;
            String str5 = wu3Var.d;
            str = (i8 < 26 && i71.d.equals(uuid) && ("video/mp4".equals(str5) || "audio/mp4".equals(str5))) ? "cenc" : str5;
            bArr2 = bArr3;
            wu3Var2 = wu3Var;
        } else {
            bArr2 = null;
            str = null;
        }
        MediaDrm mediaDrm = this.b;
        MediaDrm.KeyRequest keyRequest = mediaDrm.getKeyRequest(bArr, bArr2, str, i, hashMap);
        byte[] data = keyRequest.getData();
        if (i71.d.equals(uuid) && Build.VERSION.SDK_INT < 27) {
            data = lbf.t(data).replace('+', '-').replace('/', '_').getBytes(StandardCharsets.UTF_8);
        }
        String defaultUrl = keyRequest.getDefaultUrl();
        if (!"<LA_URL>https://x</LA_URL>".equals(defaultUrl)) {
            if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(defaultUrl)) {
                String propertyString = mediaDrm.getPropertyString("version");
                if (!Objects.equals(propertyString, "1.2")) {
                }
            }
            if (TextUtils.isEmpty(defaultUrl) && wu3Var2 != null) {
                str2 = wu3Var2.c;
                if (!TextUtils.isEmpty(str2)) {
                    defaultUrl = str2;
                }
            }
            keyRequest.getRequestType();
            return new l94(defaultUrl, data);
        }
        defaultUrl = "";
        if (TextUtils.isEmpty(defaultUrl)) {
            str2 = wu3Var2.c;
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        keyRequest.getRequestType();
        return new l94(defaultUrl, data);
    }

    @Override // n94
    public final void G(byte[] bArr, byte[] bArr2) {
        this.b.restoreKeys(bArr, bArr2);
    }

    @Override // n94
    public final int I0() {
        return 2;
    }

    @Override // n94
    public final void J0(byte[] bArr, mq8 mq8Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                vz.z(this.b, bArr, mq8Var);
            } catch (UnsupportedOperationException unused) {
                tgg.g("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // n94
    public final void T(byte[] bArr) {
        this.b.closeSession(bArr);
    }

    @Override // n94
    public final boolean X0(String str, byte[] bArr) {
        MediaCrypto mediaCrypto;
        boolean equals;
        int i = Build.VERSION.SDK_INT;
        UUID uuid = this.a;
        if (i >= 31) {
            boolean equals2 = uuid.equals(i71.e);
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
                equals = uuid.equals(i71.d);
            }
            if (equals) {
                return vz.s(mediaDrm, str, mediaDrm.getSecurityLevel(bArr));
            }
        }
        MediaCrypto mediaCrypto2 = null;
        try {
            try {
                mediaCrypto = new MediaCrypto((i >= 27 || !Objects.equals(uuid, i71.d)) ? uuid : i71.c, bArr);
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
            boolean z = !uuid.equals(i71.d);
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

    @Override // n94
    public final Map e(byte[] bArr) {
        return this.b.queryKeyStatus(bArr);
    }

    @Override // n94
    public final byte[] f0(byte[] bArr, byte[] bArr2) {
        if (i71.d.equals(this.a) && Build.VERSION.SDK_INT < 27) {
            try {
                JSONObject jSONObject = new JSONObject(lbf.t(bArr2));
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
                tgg.e("ClearKeyUtil", "Failed to adjust response data: ".concat(lbf.t(bArr2)), e);
            }
        }
        return this.b.provideKeyResponse(bArr, bArr2);
    }

    @Override // n94
    public final m94 g() {
        MediaDrm.ProvisionRequest provisionRequest = this.b.getProvisionRequest();
        return new m94(provisionRequest.getDefaultUrl(), provisionRequest.getData());
    }

    @Override // n94
    public final void p0(byte[] bArr) {
        this.b.provideProvisionResponse(bArr);
    }

    @Override // n94
    public final synchronized void release() {
        int i = this.c - 1;
        this.c = i;
        if (i == 0) {
            this.b.release();
        }
    }

    @Override // n94
    public final void s(final kq6 kq6Var) {
        this.b.setOnEventListener(new MediaDrm.OnEventListener(this) { // from class: rw4
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                c1 c1Var = ((hd3) kq6Var.b).Q;
                c1Var.getClass();
                c1Var.obtainMessage(i, bArr).sendToTarget();
            }
        });
    }

    @Override // n94
    public final qw4 x(byte[] bArr) {
        int i = Build.VERSION.SDK_INT;
        UUID uuid = this.a;
        if (i < 27 && Objects.equals(uuid, i71.d)) {
            uuid = i71.c;
        }
        return new qw4(uuid, bArr);
    }

    @Override // n94
    public final byte[] y() {
        return this.b.openSession();
    }
}
