// default package

import android.graphics.RectF;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.Uri;
import android.os.Build;
import android.os.IInterface;
import android.os.Parcel;
import android.text.Editable;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.JsonReader;
import android.util.JsonToken;
import android.view.ViewGroup;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.UUID;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cj2 implements y7a, eq2, r9f, gb2, z02, e50, yv2, to6, g84, iu9, v18 {
    public final /* synthetic */ byte a;
    public static final cj2 b = new cj2(1);
    public static final cj2 c = new cj2(2);
    public static final cj2 d = new cj2(3);
    public static final q8a e = new q8a(null, null, null, null, null);
    public static final /* synthetic */ cj2 f = new cj2(5);
    public static final cj2 h = new cj2(6);
    public static final cj2 n = new cj2(7);
    public static final cj2 r = new cj2(8);
    public static final cj2 s = new cj2(9);
    public static final /* synthetic */ cj2 w = new cj2(10);
    public static final cj2 x = new cj2(11);
    public static final cj2 y = new cj2(12);
    public static final /* synthetic */ cj2 H = new cj2(13);

    public cj2() {
        this.a = (byte) 19;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static void H5(JsonReader jsonReader, vp5 vp5Var) {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                b0b b0bVar = null;
                while (jsonReader.hasNext()) {
                    String nextName = jsonReader.nextName();
                    if (nextName.equals("BASE-ID") && jsonReader.peek().equals(JsonToken.STRING)) {
                        str = jsonReader.nextString();
                    } else if (nextName.equals("ID") && jsonReader.peek().equals(JsonToken.STRING)) {
                        str2 = jsonReader.nextString();
                    } else if (nextName.equals("URI-REPLACEMENT") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                        jsonReader.beginObject();
                        HashMap hashMap = new HashMap();
                        HashMap hashMap2 = new HashMap();
                        HashMap hashMap3 = new HashMap();
                        String str3 = null;
                        while (jsonReader.hasNext()) {
                            String nextName2 = jsonReader.nextName();
                            if (nextName2.equals("HOST") && jsonReader.peek().equals(JsonToken.STRING)) {
                                str3 = jsonReader.nextString();
                                if (str3.isEmpty()) {
                                    throw u18.c("The HOST string is present but empty");
                                }
                            } else if (nextName2.equals("PARAMS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName3 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        hashMap.put(nextName3, jsonReader.nextString());
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else if (nextName2.equals("PER-VARIANT-URIS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName4 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        hashMap2.put(nextName4, Uri.parse(jsonReader.nextString()));
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else if (nextName2.equals("PER-RENDITION-URIS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName5 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        hashMap3.put(nextName5, Uri.parse(jsonReader.nextString()));
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        b0bVar = new b0b(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str == null) {
                    throw u18.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
                if (str2 == null) {
                    throw u18.c("ID field is missing in a PATHWAY-CLONE object");
                }
                if (b0bVar == null) {
                    throw u18.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                }
                vp5Var.c(new a0b(str, str2, b0bVar));
                z = true;
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!z) {
            throw u18.c("The PATHWAY-CLONES array is present but empty");
        }
    }

    public static void I5(JsonReader jsonReader, vp5 vp5Var) {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (!hashSet.add(nextString)) {
                    throw u18.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
                vp5Var.c(nextString);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (hashSet.isEmpty()) {
            throw u18.c("The PATHWAY-PRIORITY array is present but empty");
        }
    }

    public static String J5(wj5 wj5Var) {
        String str = wj5Var.a;
        if ("br".equals(str)) {
            return "\n";
        }
        if ("img".equals(str)) {
            String str2 = (String) wj5Var.a().get("alt");
            return (str2 == null || str2.length() == 0) ? "￼" : str2;
        }
        if ("iframe".equals(str)) {
            return " ";
        }
        return null;
    }

    public static void Q5(x0h x0hVar, g96 g96Var, boolean z, TaskCompletionSource taskCompletionSource) {
        synchronized (x0hVar.G) {
            mzg mzgVar = (mzg) x0hVar.G.remove(g96Var);
            if (mzgVar == null) {
                taskCompletionSource.setResult(Boolean.FALSE);
                return;
            }
            a94 a94Var = null;
            mzgVar.b.j().b = null;
            if (z) {
                zzh zzhVar = x0hVar.B;
                a94[] a94VarArr = zzhVar == null ? null : zzhVar.b;
                if (a94VarArr != null) {
                    int length = a94VarArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        a94 a94Var2 = a94VarArr[i];
                        if ("location_updates_with_callback".equals(a94Var2.a)) {
                            a94Var = a94Var2;
                            break;
                        }
                        i++;
                    }
                    if (a94Var != null && a94Var.b() >= 1) {
                        agi agiVar = (agi) x0hVar.k();
                        ixg ixgVar = new ixg(Boolean.TRUE, taskCompletionSource);
                        Parcel R = agiVar.R();
                        int i2 = ztg.a;
                        R.writeInt(1);
                        int r2 = c9i.r(R, 20293);
                        c9i.q(R, 1, 4);
                        R.writeInt(2);
                        c9i.f(R, 3, mzgVar);
                        c9i.s(R, r2);
                        ztg.c(R, ixgVar);
                        agiVar.V(R, 89);
                    }
                }
                agi agiVar2 = (agi) x0hVar.k();
                uxg uxgVar = new uxg(taskCompletionSource);
                int i3 = mzg.c;
                IInterface queryLocalInterface = mzgVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                IInterface lkiVar = queryLocalInterface instanceof zni ? (zni) queryLocalInterface : new lki(mzgVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                IInterface queryLocalInterface2 = uxgVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                IInterface yuhVar = queryLocalInterface2 instanceof i5i ? (i5i) queryLocalInterface2 : new yuh(uxgVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                Parcel R2 = agiVar2.R();
                int i4 = ztg.a;
                R2.writeInt(1);
                int r3 = c9i.r(R2, 20293);
                c9i.q(R2, 1, 4);
                R2.writeInt(2);
                c9i.f(R2, 5, lkiVar.asBinder());
                c9i.f(R2, 6, yuhVar.asBinder());
                c9i.s(R2, r3);
                agiVar2.V(R2, 59);
            } else {
                taskCompletionSource.setResult(Boolean.TRUE);
            }
        }
    }

    public static String i() {
        UUID randomUUID = UUID.randomUUID();
        ByteBuffer wrap = ByteBuffer.wrap(new byte[17]);
        wrap.putLong(randomUUID.getMostSignificantBits());
        wrap.putLong(randomUUID.getLeastSignificantBits());
        byte[] array = wrap.array();
        byte b2 = array[0];
        array[16] = b2;
        array[0] = (byte) ((15 & b2) | jq7.w1);
        return new String(Base64.encode(array, 11), Charset.defaultCharset()).substring(0, 22);
    }

    @Override // gb2
    public final void A(nb2 nb2Var, zdc zdcVar) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final boolean A0() {
        byte b2 = this.a;
        return false;
    }

    @Override // gb2
    public final void A1(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void A2(String str, String str2) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void B0(nb2 nb2Var, jlb jlbVar, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final boolean B2(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // gb2
    public final void C0(n57 n57Var) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void C1(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final String D(long j) {
        byte b2 = this.a;
        return null;
    }

    @Override // g84
    public final p8f D1(int i, int i2) {
        return new gp3();
    }

    @Override // gb2
    public final void D2(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // e50
    public final void E(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        (i == 6 ? e50.l : i > i2 ? e50.i : i < i2 ? e50.j : e50.k).E(shortBuffer, i, shortBuffer2, i2);
    }

    @Override // gb2
    public final void E0(String str) {
        byte b2 = this.a;
    }

    @Override // yv2
    public final boolean E1(dsb dsbVar) {
        return false;
    }

    @Override // gb2
    public final void E2(nb2 nb2Var, v7c v7cVar) {
        byte b2 = this.a;
    }

    @Override // yv2
    public final Boolean F(dsb dsbVar) {
        return null;
    }

    @Override // gb2
    public final void F0(nb2 nb2Var, int i) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void F1(nb2 nb2Var, ArrayList arrayList, int i, int i2, int i3) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void F2(nb2 nb2Var, w8d w8dVar, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        switch (this.a) {
            case 5:
                return new oj7(ll2Var.K(nj7.class));
            default:
                return new nj7(ll2Var.e(q0h.class));
        }
    }

    @Override // gb2
    public final void H0(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void I(nb2 nb2Var, dsb dsbVar, RectF rectF) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final boolean I0(nb2 nb2Var, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // gb2
    public final boolean I2(n57 n57Var) {
        byte b2 = this.a;
        return true;
    }

    @Override // z02
    public final void J(o1 o1Var) {
        o1Var.run();
    }

    @Override // yv2
    public final boolean J1() {
        return false;
    }

    @Override // yv2
    public final boolean K() {
        return true;
    }

    @Override // gb2
    public final void K0(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void K1(nb2 nb2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final boolean K2(nb2 nb2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // gb2
    public final void L(nb2 nb2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void L0(nb2 nb2Var, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // yv2
    public final boolean M0(dsb dsbVar) {
        return false;
    }

    @Override // gb2
    public final void M1(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // yv2
    public final boolean N0() {
        return true;
    }

    @Override // yv2
    public final uv5 N1(ViewGroup viewGroup) {
        return null;
    }

    @Override // gb2
    public final boolean O1(nb2 nb2Var, t1d t1dVar, boolean z) {
        byte b2 = this.a;
        return false;
    }

    @Override // gb2
    public final void O2(nb2 nb2Var, w8d w8dVar, dsb dsbVar, String str) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void P(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final boolean P1() {
        byte b2 = this.a;
        return false;
    }

    @Override // yv2
    public final boolean Q(int i) {
        return false;
    }

    @Override // gb2
    public final /* synthetic */ boolean Q1(n57 n57Var) {
        byte b2 = this.a;
        return op1.a(n57Var);
    }

    @Override // gb2
    public final void Q2(nb2 nb2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final boolean R1(nb2 nb2Var, int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // e50
    public final int S(int i, int i2, int i3) {
        return (i2 == 6 ? e50.l : i2 > i3 ? e50.i : i2 < i3 ? e50.j : e50.k).S(i, i2, i3);
    }

    @Override // gb2
    public final boolean S0(nb2 nb2Var, oic oicVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // gb2
    public final void T0(nb2 nb2Var, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void T2() {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void U0() {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void U1(nb2 nb2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void U2(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void V(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void V1(k57 k57Var) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void V2(nb2 nb2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void W0(nb2 nb2Var, hu7 hu7Var) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final boolean W2(int i) {
        byte b2 = this.a;
        return false;
    }

    @Override // gb2
    public final void X0(nb2 nb2Var, long j) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final boolean X2(nb2 nb2Var, n57 n57Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // gb2
    public final boolean Y0(nb2 nb2Var) {
        byte b2 = this.a;
        return false;
    }

    @Override // gb2
    public final void Y2() {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void Z(nb2 nb2Var, int i, float f2, float f3, boolean z) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final int Z0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // gb2
    public final jt1 Z2() {
        byte b2 = this.a;
        return null;
    }

    @Override // yv2
    public final long a() {
        return 0L;
    }

    @Override // gb2
    public final void a2(nb2 nb2Var, int i) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void a3(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // r9f
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // yv2
    public final boolean b() {
        return false;
    }

    @Override // yv2
    public final n57 b1() {
        return null;
    }

    @Override // gb2
    public final void b2(nb2 nb2Var, boolean z, boolean z2) {
        byte b2 = this.a;
    }

    @Override // yv2
    public final boolean b3() {
        return true;
    }

    @Override // gb2
    public final boolean c() {
        byte b2 = this.a;
        return false;
    }

    @Override // gb2
    public final boolean c0() {
        byte b2 = this.a;
        return false;
    }

    @Override // yv2
    public final boolean c1() {
        return false;
    }

    @Override // gb2
    public final void c2(nb2 nb2Var, xcd xcdVar, String str, boolean z) {
        byte b2 = this.a;
        i4h.u(nb2Var.getContext(), str);
    }

    @Override // to6
    public final MediaCodecInfo d(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // gb2
    public final void d0(nb2 nb2Var, CharacterStyle characterStyle, boolean z) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final boolean d2(nb2 nb2Var, jlb jlbVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // y7a
    public final Object e() {
        return e;
    }

    @Override // gb2
    public final boolean e0() {
        byte b2 = this.a;
        return false;
    }

    @Override // gb2
    public final void e2(n57 n57Var, String str, String str2, String str3, String str4, int i, int i2) {
        byte b2 = this.a;
    }

    @Override // yv2
    public final boolean f() {
        return false;
    }

    @Override // yv2
    public final boolean f0() {
        return false;
    }

    @Override // gb2
    public final boolean f1(long j) {
        byte b2 = this.a;
        return false;
    }

    @Override // yv2
    public final boolean f2() {
        return false;
    }

    @Override // y7a
    public final void g(Object obj, mff mffVar) {
        byte[] bytes = ay5.d.b(q8a.Companion.serializer(), (q8a) obj).getBytes(al1.a);
        bytes.getClass();
        mffVar.a.write(bytes);
    }

    @Override // gb2
    public final int g0() {
        byte b2 = this.a;
        return 0;
    }

    @Override // yv2
    public final boolean g1() {
        return false;
    }

    @Override // gb2
    public final void g2(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // to6
    public final boolean h(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // gb2
    public final void h0(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void h1(nb2 nb2Var, boolean z) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final int i0(nb2 nb2Var) {
        byte b2 = this.a;
        return 0;
    }

    @Override // gb2
    public final boolean i2() {
        byte b2 = this.a;
        return false;
    }

    @Override // v18
    public final Object j(Uri uri, t63 t63Var) {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(t63Var));
        try {
            if (!jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                throw u18.c("Steering manifest JSON should be an object at root");
            }
            vp5 vp5Var = new vp5(4);
            vp5 vp5Var2 = new vp5(4);
            jsonReader.beginObject();
            Uri uri2 = null;
            int i = 1;
            long j = -9223372036854775807L;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                if (nextName.equals("VERSION") && jsonReader.peek().equals(JsonToken.NUMBER)) {
                    i = jsonReader.nextInt();
                } else if (nextName.equals("TTL") && jsonReader.peek().equals(JsonToken.NUMBER)) {
                    j = jsonReader.nextInt() * 1000;
                } else if (nextName.equals("RELOAD-URI") && jsonReader.peek().equals(JsonToken.STRING)) {
                    uri2 = Uri.parse(jsonReader.nextString());
                } else if (nextName.equals("PATHWAY-PRIORITY") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                    I5(jsonReader, vp5Var);
                } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                    H5(jsonReader, vp5Var2);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            da9 g = vp5Var.g();
            if (g.isEmpty()) {
                throw u18.c("PATHWAY-PRIORITY field is missing");
            }
            c0b c0bVar = new c0b(i, j, uri2, g, vp5Var2.g());
            jsonReader.close();
            return c0bVar;
        } catch (Throwable th) {
            try {
                jsonReader.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // gb2
    public final void j0(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void j1(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void j2(nb2 nb2Var, tr0 tr0Var) {
        byte b2 = this.a;
    }

    @Override // y7a
    public final Object k(FileInputStream fileInputStream) {
        try {
            ay5 ay5Var = ay5.d;
            String str = new String(j5h.b(fileInputStream), al1.a);
            hjh hjhVar = ay5Var.b;
            return (q8a) ay5Var.a(q8a.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new hx2("Cannot parse session configs", e2);
        }
    }

    @Override // gb2
    public final tu1 k0() {
        byte b2 = this.a;
        return null;
    }

    @Override // gb2
    public final boolean l() {
        byte b2 = this.a;
        return true;
    }

    @Override // to6
    public final boolean m(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    @Override // to6
    public final int n() {
        return MediaCodecList.getCodecCount();
    }

    @Override // gb2
    public final void n0(n57 n57Var) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void p() {
        byte b2 = this.a;
    }

    @Override // gb2
    public final boolean p0(nb2 nb2Var, boc bocVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // gb2
    public final void p1(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void p2() {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void q(nb2 nb2Var, aqc aqcVar, boolean z, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void q1(nb2 nb2Var, boc bocVar, fec fecVar, int i) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final boolean q2(pn pnVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // yv2
    public final bfc r() {
        return null;
    }

    @Override // gb2
    public final void r1(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void s(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void s1(nb2 nb2Var, float f2, float f3) {
        byte b2 = this.a;
    }

    @Override // z02
    public final boolean s2() {
        return false;
    }

    @Override // yv2
    public final boolean t() {
        return false;
    }

    @Override // yv2
    public final boolean t0(dsb dsbVar) {
        return false;
    }

    @Override // gb2
    public final boolean t1(nb2 nb2Var, t1d t1dVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // gb2
    public final boolean t2(nb2 nb2Var, w8d w8dVar) {
        byte b2 = this.a;
        return false;
    }

    @Override // yv2
    public final boc u() {
        return null;
    }

    @Override // gb2
    public final void u0(int i) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final String u1(nb2 nb2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // gb2
    public final boolean v0() {
        byte b2 = this.a;
        return false;
    }

    @Override // gb2
    public final void v1(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void v2(nb2 nb2Var, TLObject tLObject, boolean z) {
        byte b2 = this.a;
    }

    @Override // to6
    public final boolean w() {
        return false;
    }

    @Override // gb2
    public final CharacterStyle w0(nb2 nb2Var) {
        byte b2 = this.a;
        return null;
    }

    @Override // yv2
    public final String w1(boolean z) {
        return null;
    }

    @Override // gb2
    public final void w2(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // z02
    public final boolean x0() {
        return false;
    }

    @Override // gb2
    public final void x2(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // yv2
    public final boolean y() {
        return true;
    }

    @Override // gb2
    public final void y1() {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void z() {
        byte b2 = this.a;
    }

    @Override // gb2
    public final void z1(nb2 nb2Var) {
        byte b2 = this.a;
    }

    @Override // gb2
    public final sg8 z2() {
        byte b2 = this.a;
        return null;
    }

    public /* synthetic */ cj2(byte b2) {
        this.a = b2;
    }

    private final void A5() {
    }

    private final void D0() {
    }

    private final void E5() {
    }

    private final void F5() {
    }

    private final void G0() {
    }

    private final void G3() {
    }

    private final void G5() {
    }

    private final void H3() {
    }

    private final void I3() {
    }

    private final void N5() {
    }

    private final void O() {
    }

    private final void O5() {
    }

    private final void P0() {
    }

    private final void P5() {
    }

    private final void R() {
    }

    private final void a0() {
    }

    private final void t4() {
    }

    private final void u4() {
    }

    private final void v4() {
    }

    private final void y5() {
    }

    private final void z5() {
    }

    @Override // yv2
    public final void C2() {
    }

    @Override // g84
    public final void J0() {
    }

    @Override // z02
    public final void O0() {
    }

    @Override // z02
    public final void d1() {
    }

    @Override // yv2
    public final void l0() {
    }

    @Override // yv2
    public final void m2() {
    }

    @Override // yv2
    public final void o0() {
    }

    private final void B1(nb2 nb2Var) {
    }

    private final void B5(int i) {
    }

    private final void C5(int i) {
    }

    private final void D5(int i) {
    }

    private final void F4(String str) {
    }

    private final void G1(nb2 nb2Var) {
    }

    private final void G2(k57 k57Var) {
    }

    private final void G4(String str) {
    }

    private final void H2(k57 k57Var) {
    }

    private final void H4(String str) {
    }

    private final void J2(nb2 nb2Var) {
    }

    private final void K5(n57 n57Var) {
    }

    private final void L2(nb2 nb2Var) {
    }

    private final void L5(n57 n57Var) {
    }

    private final void M2(nb2 nb2Var) {
    }

    private final void M5(n57 n57Var) {
    }

    private final void O4(nb2 nb2Var) {
    }

    private final void P4(nb2 nb2Var) {
    }

    private final void Q4(nb2 nb2Var) {
    }

    private final void R0(nb2 nb2Var) {
    }

    private final void U4(nb2 nb2Var) {
    }

    private final void V3(nb2 nb2Var) {
    }

    private final void V4(nb2 nb2Var) {
    }

    private final void W3(nb2 nb2Var) {
    }

    private final void W4(nb2 nb2Var) {
    }

    private final void X3(nb2 nb2Var) {
    }

    private final void X4(n57 n57Var) {
    }

    private final void Y4(n57 n57Var) {
    }

    private final void Z4(n57 n57Var) {
    }

    private final void a1(nb2 nb2Var) {
    }

    private final void a5(nb2 nb2Var) {
    }

    private final void b0(nb2 nb2Var) {
    }

    private final void b5(nb2 nb2Var) {
    }

    private final void c3(nb2 nb2Var) {
    }

    private final void c5(nb2 nb2Var) {
    }

    private final void d3(nb2 nb2Var) {
    }

    private final void e1(nb2 nb2Var) {
    }

    private final void e3(nb2 nb2Var) {
    }

    private final void e4(nb2 nb2Var) {
    }

    private final void f4(nb2 nb2Var) {
    }

    private final void g4(nb2 nb2Var) {
    }

    private final void g5(nb2 nb2Var) {
    }

    private final void h4(nb2 nb2Var) {
    }

    private final void h5(nb2 nb2Var) {
    }

    private final void i3(nb2 nb2Var) {
    }

    private final void i4(nb2 nb2Var) {
    }

    private final void i5(nb2 nb2Var) {
    }

    private final void j3(nb2 nb2Var) {
    }

    private final void j4(nb2 nb2Var) {
    }

    private final void k2(nb2 nb2Var) {
    }

    private final void k3(nb2 nb2Var) {
    }

    private final void k4(nb2 nb2Var) {
    }

    private final void l4(nb2 nb2Var) {
    }

    private final void m0(nb2 nb2Var) {
    }

    private final void m4(nb2 nb2Var) {
    }

    private final void o2(nb2 nb2Var) {
    }

    private final void q4(nb2 nb2Var) {
    }

    private final void r0(nb2 nb2Var) {
    }

    private final void r2(nb2 nb2Var) {
    }

    private final void r4(nb2 nb2Var) {
    }

    private final void s0(nb2 nb2Var) {
    }

    private final void s4(nb2 nb2Var) {
    }

    private final void u2(k57 k57Var) {
    }

    private final void u3(nb2 nb2Var) {
    }

    private final void v3(nb2 nb2Var) {
    }

    private final void w3(nb2 nb2Var) {
    }

    private final void x1(nb2 nb2Var) {
    }

    private final void x3(nb2 nb2Var) {
    }

    private final void y0(nb2 nb2Var) {
    }

    private final void y3(nb2 nb2Var) {
    }

    private final void z0(nb2 nb2Var) {
    }

    private final void z3(nb2 nb2Var) {
    }

    @Override // yv2
    public final void C(dsb dsbVar) {
    }

    @Override // g84
    public final void I1(qy9 qy9Var) {
    }

    @Override // yv2
    public final void R2(String str) {
    }

    @Override // yv2
    public final void S1(o6a o6aVar) {
    }

    @Override // yv2
    public final void T(dsb dsbVar) {
    }

    @Override // yv2
    public final void V0(String str) {
    }

    @Override // yv2
    public final void W(dsb dsbVar) {
    }

    @Override // yv2
    public final void Y(String str) {
    }

    @Override // z02
    public final void k1(Object obj) {
    }

    @Override // yv2
    public final void n2(dsb dsbVar) {
    }

    @Override // z02
    public final void q0(w8d w8dVar) {
    }

    @Override // yv2
    public final void v(dsb dsbVar) {
    }

    @Override // yv2
    public final void y2(dsb dsbVar) {
    }

    private final void D3(nb2 nb2Var, int i) {
    }

    private final void E3(nb2 nb2Var, int i) {
    }

    private final void F3(nb2 nb2Var, int i) {
    }

    private final void H(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void I4(nb2 nb2Var, long j) {
    }

    private final void J4(nb2 nb2Var, long j) {
    }

    private final void K4(nb2 nb2Var, long j) {
    }

    private final void M(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void N(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void N2(nb2 nb2Var, tr0 tr0Var) {
    }

    private final void P2(nb2 nb2Var, tr0 tr0Var) {
    }

    private final void S2(nb2 nb2Var, tr0 tr0Var) {
    }

    private final void Y3(String str, String str2) {
    }

    private final void Z3(String str, String str2) {
    }

    private final void a4(String str, String str2) {
    }

    private final void d5(nb2 nb2Var, hu7 hu7Var) {
    }

    private final void e5(nb2 nb2Var, hu7 hu7Var) {
    }

    private final void f3(nb2 nb2Var, v7c v7cVar) {
    }

    private final void f5(nb2 nb2Var, hu7 hu7Var) {
    }

    private final void g3(nb2 nb2Var, v7c v7cVar) {
    }

    private final void h3(nb2 nb2Var, v7c v7cVar) {
    }

    private final void i1(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void j5(nb2 nb2Var, boolean z) {
    }

    private final void l1(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void l5(nb2 nb2Var, boolean z) {
    }

    private final void n5(nb2 nb2Var, boolean z) {
    }

    private final void o1(nb2 nb2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    private final void o3(nb2 nb2Var, int i) {
    }

    private final void p3(nb2 nb2Var, int i) {
    }

    private final void p5(nb2 nb2Var, boolean z) {
    }

    private final void q3(nb2 nb2Var, int i) {
    }

    private final void r3(nb2 nb2Var, zdc zdcVar) {
    }

    private final void r5(nb2 nb2Var, boolean z) {
    }

    private final void s3(nb2 nb2Var, zdc zdcVar) {
    }

    private final void t3(nb2 nb2Var, zdc zdcVar) {
    }

    private final void t5(nb2 nb2Var, boolean z) {
    }

    @Override // yv2
    public final void X(a5c a5cVar, boolean z) {
    }

    @Override // yv2
    public final void Z1(Object obj, Object obj2) {
    }

    @Override // yv2
    public final void m1(uzc uzcVar, String str) {
    }

    private final void B(nb2 nb2Var, float f2, float f3) {
    }

    private final void J3(nb2 nb2Var, float f2, float f3) {
    }

    private final void K3(nb2 nb2Var, float f2, float f3) {
    }

    private final void L3(nb2 nb2Var, float f2, float f3) {
    }

    private final void R4(nb2 nb2Var, float f2, float f3) {
    }

    private final void S4(nb2 nb2Var, float f2, float f3) {
    }

    private final void T4(nb2 nb2Var, float f2, float f3) {
    }

    private final void X1(nb2 nb2Var, TLObject tLObject, boolean z) {
    }

    private final void Y1(nb2 nb2Var, TLObject tLObject, boolean z) {
    }

    private final void b4(nb2 nb2Var, dsb dsbVar, RectF rectF) {
    }

    private final void c4(nb2 nb2Var, dsb dsbVar, RectF rectF) {
    }

    private final void d4(nb2 nb2Var, dsb dsbVar, RectF rectF) {
    }

    private final void h2(nb2 nb2Var, TLObject tLObject, boolean z) {
    }

    private final void k5(nb2 nb2Var, boolean z, boolean z2) {
    }

    private final void l3(nb2 nb2Var, int i, int i2) {
    }

    private final void m3(nb2 nb2Var, int i, int i2) {
    }

    private final void m5(nb2 nb2Var, boolean z, boolean z2) {
    }

    private final void n3(nb2 nb2Var, int i, int i2) {
    }

    private final void n4(nb2 nb2Var, float f2, float f3) {
    }

    private final void o(nb2 nb2Var, float f2, float f3) {
    }

    private final void o4(nb2 nb2Var, float f2, float f3) {
    }

    private final void o5(nb2 nb2Var, boolean z, boolean z2) {
    }

    private final void p4(nb2 nb2Var, float f2, float f3) {
    }

    private final void q5(nb2 nb2Var, boolean z, boolean z2) {
    }

    private final void s5(nb2 nb2Var, boolean z, boolean z2) {
    }

    private final void u5(nb2 nb2Var, boolean z, boolean z2) {
    }

    private final void w4(nb2 nb2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void x(nb2 nb2Var, float f2, float f3) {
    }

    private final void x4(nb2 nb2Var, CharacterStyle characterStyle, boolean z) {
    }

    private final void y4(nb2 nb2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // yv2
    public final void l2(CharSequence charSequence, String str, aw1 aw1Var) {
    }

    private final void A3(nb2 nb2Var, float f2, float f3, boolean z) {
    }

    private final void A4(nb2 nb2Var, w8d w8dVar, float f2, float f3) {
    }

    private final void B3(nb2 nb2Var, float f2, float f3, boolean z) {
    }

    private final void B4(nb2 nb2Var, w8d w8dVar, float f2, float f3) {
    }

    private final void C3(nb2 nb2Var, float f2, float f3, boolean z) {
    }

    private final void C4(nb2 nb2Var, w8d w8dVar, dsb dsbVar, String str) {
    }

    private final void D4(nb2 nb2Var, w8d w8dVar, dsb dsbVar, String str) {
    }

    private final void E4(nb2 nb2Var, w8d w8dVar, dsb dsbVar, String str) {
    }

    private final void M3(nb2 nb2Var, boc bocVar, fec fecVar, int i) {
    }

    private final void N3(nb2 nb2Var, boc bocVar, fec fecVar, int i) {
    }

    private final void O3(nb2 nb2Var, boc bocVar, fec fecVar, int i) {
    }

    private final void z4(nb2 nb2Var, w8d w8dVar, float f2, float f3) {
    }

    @Override // iu9
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
    }

    @Override // iu9
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
    }

    private final void L4(nb2 nb2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void M4(nb2 nb2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void N4(nb2 nb2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    private final void P3(nb2 nb2Var, aqc aqcVar, boolean z, float f2, float f3) {
    }

    private final void Q3(nb2 nb2Var, aqc aqcVar, boolean z, float f2, float f3) {
    }

    private final void R3(nb2 nb2Var, aqc aqcVar, boolean z, float f2, float f3) {
    }

    private final void S3(nb2 nb2Var, int i, float f2, float f3, boolean z) {
    }

    private final void T3(nb2 nb2Var, int i, float f2, float f3, boolean z) {
    }

    private final void U3(nb2 nb2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // yv2
    public final void Q0(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // z02
    public final void T1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    @Override // z02
    public final void n1(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void H1(nb2 nb2Var, jlb jlbVar, int i, float f2, float f3, boolean z) {
    }

    private final void L1(nb2 nb2Var, jlb jlbVar, int i, float f2, float f3, boolean z) {
    }

    private final void W1(nb2 nb2Var, jlb jlbVar, int i, float f2, float f3, boolean z) {
    }

    @Override // yv2
    public final void U(dsb dsbVar, String str, Object obj, boolean z, int i, int i2) {
    }

    private final void v5(n57 n57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void w5(n57 n57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    private final void x5(n57 n57Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
