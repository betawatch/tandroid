// default package

import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class et4 {
    public static final String A0;
    public static final String B0;
    public static final String C0;
    public static final String D0;
    public static final String E0;
    public static final String F0;
    public static final String G0;
    public static final String H0;
    public static final String I0;
    public static final String J0;
    public static final String K0;
    public static final String L0;
    public static final String M0;
    public static final String N0;
    public static final String O0;
    public static final et4 Z = new et4(new dt4());
    public static final String a0 = "0";
    public static final String b0 = "1";
    public static final String c0 = "2";
    public static final String d0 = "3";
    public static final String e0 = "4";
    public static final String f0 = "5";
    public static final String g0 = "6";
    public static final String h0 = "7";
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public static final String n0;
    public static final String o0;
    public static final String p0;
    public static final String q0;
    public static final String r0;
    public static final String s0;
    public static final String t0;
    public static final String u0;
    public static final String v0;
    public static final String w0;
    public static final String x0;
    public static final String y0;
    public static final String z0;
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final float F;
    public final int G;
    public final boolean H;
    public final float I;
    public final byte[] J;
    public final int K;
    public final xn2 L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public final int V;
    public final int W;
    public final int X;
    public int Y;
    public final String a;
    public final String b;
    public final fv5 c;
    public final String d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final on7 m;
    public final String n;
    public boolean o;
    public long p;
    public int q;
    public String r;
    public final String s;
    public final String t;
    public final int u;
    public final int v;
    public final List w;
    public final xu3 x;
    public final long y;
    public final boolean z;

    static {
        String str = lbf.a;
        i0 = "9";
        j0 = "a";
        k0 = "b";
        l0 = "c";
        m0 = "d";
        n0 = "e";
        o0 = "f";
        p0 = "g";
        q0 = "h";
        r0 = "i";
        s0 = "j";
        t0 = "k";
        u0 = "l";
        v0 = "m";
        w0 = "n";
        x0 = "o";
        y0 = "p";
        z0 = "q";
        A0 = "r";
        B0 = "s";
        C0 = "t";
        D0 = "u";
        E0 = "v";
        F0 = "w";
        G0 = "x";
        H0 = "y";
        I0 = "z";
        J0 = "10";
        K0 = "11";
        L0 = "12";
        M0 = "13";
        N0 = "14";
        O0 = "15";
    }

    public et4(dt4 dt4Var) {
        boolean z;
        String str;
        this.a = dt4Var.a;
        String Y = lbf.Y(dt4Var.d);
        this.d = Y;
        if (dt4Var.c.isEmpty() && dt4Var.b != null) {
            this.c = fv5.u(new v56(Y, dt4Var.b));
            this.b = dt4Var.b;
        } else if (dt4Var.c.isEmpty() || dt4Var.b != null) {
            if (!dt4Var.c.isEmpty() || dt4Var.b != null) {
                for (int i = 0; i < dt4Var.c.size(); i++) {
                    if (!((v56) dt4Var.c.get(i)).b.equals(dt4Var.b)) {
                    }
                }
                z = false;
                wyh.q(z);
                this.c = dt4Var.c;
                this.b = dt4Var.b;
            }
            z = true;
            wyh.q(z);
            this.c = dt4Var.c;
            this.b = dt4Var.b;
        } else {
            fv5 fv5Var = dt4Var.c;
            this.c = fv5Var;
            int size = fv5Var.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    str = ((v56) fv5Var.get(0)).b;
                    break;
                }
                Object obj = fv5Var.get(i2);
                i2++;
                v56 v56Var = (v56) obj;
                if (TextUtils.equals(v56Var.a, Y)) {
                    str = v56Var.b;
                    break;
                }
            }
            this.b = str;
        }
        this.e = dt4Var.e;
        wyh.p("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", dt4Var.h == 0 || (dt4Var.f & 32768) != 0);
        this.f = dt4Var.f;
        this.g = dt4Var.g;
        this.h = dt4Var.h;
        int i3 = dt4Var.i;
        this.i = i3;
        int i4 = dt4Var.j;
        this.j = i4;
        this.k = i4 != -1 ? i4 : i3;
        this.l = dt4Var.k;
        this.m = dt4Var.l;
        this.n = dt4Var.m;
        this.o = dt4Var.n;
        this.p = dt4Var.o;
        this.q = dt4Var.q;
        this.r = dt4Var.p;
        this.s = dt4Var.r;
        this.t = dt4Var.s;
        this.u = dt4Var.t;
        this.v = dt4Var.u;
        List list = dt4Var.v;
        this.w = list == null ? Collections.EMPTY_LIST : list;
        xu3 xu3Var = dt4Var.w;
        this.x = xu3Var;
        this.y = dt4Var.x;
        this.z = dt4Var.y;
        this.A = dt4Var.z;
        this.B = dt4Var.A;
        this.C = dt4Var.B;
        this.D = dt4Var.C;
        this.E = dt4Var.D;
        this.F = dt4Var.E;
        int i5 = dt4Var.F;
        this.G = i5 == -1 ? 0 : i5;
        this.H = dt4Var.G;
        float f = dt4Var.H;
        this.I = f == -1.0f ? 1.0f : f;
        this.J = dt4Var.I;
        this.K = dt4Var.J;
        this.L = dt4Var.K;
        this.M = dt4Var.L;
        int i6 = dt4Var.M;
        this.N = i6;
        int i7 = dt4Var.N;
        this.O = i7;
        if (i6 != -1 && i7 != -1) {
            if (!(Integer.bitCount(i7) == i6)) {
                rfe.b(q1i.a("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i6), Integer.valueOf(i7)));
                throw null;
            }
        }
        this.P = dt4Var.O;
        this.Q = dt4Var.P;
        int i8 = dt4Var.Q;
        this.R = i8 == -1 ? 0 : i8;
        int i9 = dt4Var.R;
        this.S = i9 != -1 ? i9 : 0;
        this.T = dt4Var.S;
        this.U = dt4Var.T;
        this.V = dt4Var.U;
        this.W = dt4Var.V;
        int i10 = dt4Var.W;
        if (i10 != 0 || xu3Var == null) {
            this.X = i10;
        } else {
            this.X = 1;
        }
    }

    public static String d(et4 et4Var) {
        float f;
        char c;
        int i;
        String str;
        String str2;
        float f2;
        if (et4Var == null) {
            return "null";
        }
        int i2 = et4Var.e;
        fv5 fv5Var = et4Var.c;
        String str3 = et4Var.d;
        int i3 = et4Var.P;
        int i4 = et4Var.O;
        int i5 = et4Var.N;
        int i6 = et4Var.M;
        int i7 = et4Var.G;
        float f3 = et4Var.F;
        int i8 = et4Var.C;
        xn2 xn2Var = et4Var.L;
        float f4 = et4Var.I;
        int i9 = et4Var.E;
        int i10 = et4Var.D;
        int i11 = et4Var.B;
        int i12 = et4Var.A;
        xu3 xu3Var = et4Var.x;
        String str4 = et4Var.l;
        float f5 = et4Var.g;
        int i13 = et4Var.k;
        String str5 = et4Var.n;
        String str6 = et4Var.s;
        int i14 = et4Var.f;
        hx5 hx5Var = new hx5(String.valueOf(','));
        StringBuilder s = sh4.s("id=");
        s.append(et4Var.a);
        s.append(", mimeType=");
        s.append(et4Var.t);
        if (str6 != null) {
            s.append(", container=");
            s.append(str6);
        }
        if (str5 != null) {
            s.append(", primaryGroupId=");
            s.append(str5);
        }
        if (i13 != -1) {
            s.append(", bitrate=");
            s.append(i13);
        }
        float f6 = -1.0f;
        if (f5 != -1.0f) {
            s.append(", selectionPriority=");
            s.append(f5);
        }
        if (str4 != null) {
            s.append(", codecs=");
            s.append(str4);
        }
        if (xu3Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i15 = 0;
            while (i15 < xu3Var.d) {
                UUID uuid = xu3Var.a[i15].b;
                if (uuid.equals(i71.c)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(i71.d)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(i71.f)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(i71.e)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(i71.b)) {
                    linkedHashSet.add("universal");
                } else {
                    f2 = f6;
                    linkedHashSet.add("unknown (" + uuid + ")");
                    i15++;
                    f6 = f2;
                }
                f2 = f6;
                i15++;
                f6 = f2;
            }
            f = f6;
            c = 0;
            s.append(", drm=[");
            hx5Var.a(s, linkedHashSet.iterator());
            s.append(']');
        } else {
            f = -1.0f;
            c = 0;
        }
        if (i12 != -1 && i11 != -1) {
            s.append(", res=");
            s.append(i12);
            s.append("x");
            s.append(i11);
        }
        if (i10 != -1 && i9 != -1) {
            s.append(", decRes=");
            s.append(i10);
            s.append("x");
            s.append(i9);
        }
        double d = f4;
        if (Math.copySign(d - 1.0d, 1.0d) > 0.001d && d != 1.0d) {
            Double.isNaN(d);
            s.append(", par=");
            Object[] objArr = new Object[1];
            objArr[c] = Float.valueOf(f4);
            String str7 = lbf.a;
            s.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (xn2Var != null) {
            int i16 = xn2Var.f;
            int i17 = xn2Var.e;
            if ((i17 != -1 && i16 != -1) || xn2Var.f()) {
                s.append(", color=");
                if (xn2Var.f()) {
                    String c2 = xn2.c(xn2Var.a);
                    String b = xn2.b(xn2Var.b);
                    String e = xn2.e(xn2Var.c);
                    String str8 = lbf.a;
                    Locale locale = Locale.US;
                    str2 = h50.j(c2, "/", b, "/", e);
                } else {
                    str2 = "NA/NA/NA";
                }
                s.append(str2 + "/" + ((i17 == -1 || i16 == -1) ? "NA/NA" : sh4.o(i17, i16, "/")));
            }
        }
        if (i8 != -1) {
            s.append(", pixelFormat=");
            s.append(i8);
        }
        if (f3 != f) {
            s.append(", fps=");
            s.append(f3);
        }
        if (i7 != 0) {
            s.append(", rotation=");
            s.append(i7);
        }
        if (et4Var.H) {
            s.append(", mirrorHorizontal");
        }
        if (i6 != -1) {
            s.append(", maxSubLayers=");
            s.append(i6);
        }
        if (i5 != -1) {
            s.append(", channels=");
            s.append(i5);
        }
        if (i4 != -1) {
            s.append(", channel_mask=");
            s.append(i4);
        }
        if (i3 != -1) {
            s.append(", sample_rate=");
            s.append(i3);
        }
        if (str3 != null) {
            s.append(", language=");
            s.append(str3);
        }
        if (!fv5Var.isEmpty()) {
            s.append(", labels=[");
            hx5Var.a(s, suh.b(fv5Var, new h51((byte) 7)).iterator());
            s.append("]");
        }
        if (i2 != 0) {
            s.append(", selectionFlags=[");
            String str9 = lbf.a;
            ArrayList arrayList = new ArrayList();
            if ((i2 & 4) != 0) {
                arrayList.add(CallAudioDevice.NAME_AUTO);
            }
            if ((i2 & 1) != 0) {
                arrayList.add("default");
            }
            if ((i2 & 2) != 0) {
                arrayList.add("forced");
            }
            hx5Var.a(s, arrayList.iterator());
            s.append("]");
        }
        if (i14 != 0) {
            s.append(", roleFlags=[");
            String str10 = lbf.a;
            ArrayList arrayList2 = new ArrayList();
            if ((i14 & 1) != 0) {
                arrayList2.add("main");
            }
            if ((i14 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i14 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i14 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i14 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i14 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i14 & 64) != 0) {
                arrayList2.add("caption");
            }
            i = i14;
            if ((i & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((i & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i & TLObject.FLAG_12) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i & TLObject.FLAG_13) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i & TLObject.FLAG_14) != 0) {
                arrayList2.add("trick-play");
            }
            if ((i & 32768) != 0) {
                arrayList2.add("auxiliary");
            }
            hx5Var.a(s, arrayList2.iterator());
            s.append("]");
        } else {
            i = i14;
        }
        if ((i & 32768) != 0) {
            s.append(", auxiliaryTrackType=");
            int i18 = et4Var.h;
            String str11 = lbf.a;
            if (i18 == 0) {
                str = "undefined";
            } else if (i18 == 1) {
                str = "original";
            } else if (i18 == 2) {
                str = "depth-linear";
            } else if (i18 == 3) {
                str = "depth-inverse";
            } else {
                if (i18 != 4) {
                    rfe.b("Unsupported auxiliary track type");
                    return null;
                }
                str = "depth metadata";
            }
            s.append(str);
        }
        return s.toString();
    }

    public final dt4 a() {
        dt4 dt4Var = new dt4();
        dt4Var.a = this.a;
        dt4Var.b = this.b;
        dt4Var.c = this.c;
        dt4Var.d = this.d;
        dt4Var.e = this.e;
        dt4Var.f = this.f;
        dt4Var.g = this.g;
        dt4Var.i = this.i;
        dt4Var.j = this.j;
        dt4Var.k = this.l;
        dt4Var.l = this.m;
        dt4Var.m = this.n;
        dt4Var.r = this.s;
        dt4Var.s = this.t;
        dt4Var.t = this.u;
        dt4Var.u = this.v;
        dt4Var.v = this.w;
        dt4Var.w = this.x;
        dt4Var.x = this.y;
        dt4Var.y = this.z;
        dt4Var.z = this.A;
        dt4Var.A = this.B;
        dt4Var.B = this.C;
        dt4Var.C = this.D;
        dt4Var.D = this.E;
        dt4Var.E = this.F;
        dt4Var.F = this.G;
        dt4Var.G = this.H;
        dt4Var.H = this.I;
        dt4Var.I = this.J;
        dt4Var.J = this.K;
        dt4Var.K = this.L;
        dt4Var.L = this.M;
        dt4Var.M = this.N;
        dt4Var.N = this.O;
        dt4Var.O = this.P;
        dt4Var.P = this.Q;
        dt4Var.Q = this.R;
        dt4Var.R = this.S;
        dt4Var.S = this.T;
        dt4Var.T = this.U;
        dt4Var.U = this.V;
        dt4Var.V = this.W;
        dt4Var.W = this.X;
        dt4Var.n = this.o;
        dt4Var.o = this.p;
        dt4Var.q = this.q;
        dt4Var.p = this.r;
        return dt4Var;
    }

    public final int b() {
        int i;
        int i2 = this.A;
        if (i2 == -1 || (i = this.B) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public final boolean c(et4 et4Var) {
        List list = this.w;
        if (list.size() != et4Var.w.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) et4Var.w.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final et4 e(et4 et4Var) {
        String str;
        fv5 fv5Var;
        String str2;
        int i;
        float f;
        if (this == et4Var) {
            return this;
        }
        int h = xn7.h(this.t);
        String str3 = et4Var.a;
        float f2 = et4Var.g;
        int i2 = et4Var.V;
        int i3 = et4Var.W;
        String str4 = et4Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        fv5 fv5Var2 = (!et4Var.c.isEmpty() ? et4Var : this).c;
        if ((h != 3 && h != 1) || (str = et4Var.d) == null) {
            str = this.d;
        }
        int i4 = this.i;
        if (i4 == -1) {
            i4 = et4Var.i;
        }
        int i5 = this.j;
        if (i5 == -1) {
            i5 = et4Var.j;
        }
        String str5 = this.l;
        if (str5 == null) {
            String y = lbf.y(h, et4Var.l);
            if (lbf.j0(y).length == 1) {
                str5 = y;
            }
        }
        String str6 = this.n;
        if (str6 == null) {
            str6 = et4Var.n;
        }
        on7 on7Var = et4Var.m;
        on7 on7Var2 = this.m;
        if (on7Var2 != null) {
            on7Var = on7Var2.b(on7Var);
        }
        float f3 = this.F;
        if (f3 == -1.0f) {
            fv5Var = fv5Var2;
            if (h == 2) {
                f3 = et4Var.F;
            }
        } else {
            fv5Var = fv5Var2;
        }
        int i6 = this.e | et4Var.e;
        int i7 = this.f | et4Var.f;
        xu3 xu3Var = et4Var.x;
        ArrayList arrayList = new ArrayList();
        if (xu3Var != null) {
            String str7 = xu3Var.c;
            wu3[] wu3VarArr = xu3Var.a;
            int length = wu3VarArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8;
                wu3 wu3Var = wu3VarArr[i9];
                int i10 = length;
                if (wu3Var.e != null) {
                    arrayList.add(wu3Var);
                }
                i8 = i9 + 1;
                length = i10;
            }
            str2 = str7;
        } else {
            str2 = null;
        }
        xu3 xu3Var2 = this.x;
        if (xu3Var2 != null) {
            if (str2 == null) {
                str2 = xu3Var2.c;
            }
            int size = arrayList.size();
            wu3[] wu3VarArr2 = xu3Var2.a;
            String str8 = str2;
            int length2 = wu3VarArr2.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i11;
                wu3 wu3Var2 = wu3VarArr2[i12];
                int i13 = length2;
                if (wu3Var2.e != null) {
                    UUID uuid = wu3Var2.b;
                    f = f3;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size) {
                            i = size;
                            arrayList.add(wu3Var2);
                            break;
                        }
                        i = size;
                        if (!((wu3) arrayList.get(i14)).b.equals(uuid)) {
                            i14++;
                            size = i;
                        }
                    }
                } else {
                    i = size;
                    f = f3;
                }
                i11 = i12 + 1;
                length2 = i13;
                f3 = f;
                size = i;
            }
            str2 = str8;
        }
        float f4 = f3;
        xu3 xu3Var3 = arrayList.isEmpty() ? null : new xu3(str2, arrayList);
        dt4 a = a();
        a.a = str3;
        a.b = str4;
        a.c = fv5.q(fv5Var);
        a.d = str;
        a.e = i6;
        a.f = i7;
        a.g = f2;
        a.i = i4;
        a.j = i5;
        a.k = str5;
        a.l = on7Var;
        a.m = str6;
        a.w = xu3Var3;
        a.a(f4);
        a.U = i2;
        a.V = i3;
        return new et4(a);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || et4.class != obj.getClass()) {
            return false;
        }
        et4 et4Var = (et4) obj;
        int i2 = this.Y;
        return (i2 == 0 || (i = et4Var.Y) == 0 || i2 == i) && this.e == et4Var.e && this.f == et4Var.f && this.h == et4Var.h && this.i == et4Var.i && this.j == et4Var.j && this.u == et4Var.u && this.y == et4Var.y && this.A == et4Var.A && this.B == et4Var.B && this.C == et4Var.C && this.D == et4Var.D && this.E == et4Var.E && this.G == et4Var.G && this.H == et4Var.H && this.K == et4Var.K && this.M == et4Var.M && this.N == et4Var.N && this.O == et4Var.O && this.P == et4Var.P && this.Q == et4Var.Q && this.R == et4Var.R && this.S == et4Var.S && this.T == et4Var.T && this.V == et4Var.V && this.W == et4Var.W && this.X == et4Var.X && Float.compare(this.F, et4Var.F) == 0 && Float.compare(this.g, et4Var.g) == 0 && Float.compare(this.I, et4Var.I) == 0 && Objects.equals(this.a, et4Var.a) && Objects.equals(this.b, et4Var.b) && this.c.equals(et4Var.c) && Objects.equals(this.l, et4Var.l) && Objects.equals(this.n, et4Var.n) && Objects.equals(this.s, et4Var.s) && Objects.equals(this.t, et4Var.t) && Objects.equals(this.d, et4Var.d) && Arrays.equals(this.J, et4Var.J) && Objects.equals(this.m, et4Var.m) && Objects.equals(this.L, et4Var.L) && Objects.equals(this.x, et4Var.x) && c(et4Var);
    }

    public final int hashCode() {
        int i = this.Y;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int hashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.b;
        int hashCode2 = (this.c.hashCode() + ((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.d;
        int floatToIntBits = (((((((Float.floatToIntBits(this.g) + ((((((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.e) * 31) + this.f) * 31)) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31;
        String str4 = this.l;
        int hashCode3 = (floatToIntBits + (str4 == null ? 0 : str4.hashCode())) * 31;
        on7 on7Var = this.m;
        int hashCode4 = (hashCode3 + (on7Var == null ? 0 : on7Var.hashCode())) * 961;
        String str5 = this.n;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.s;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.t;
        int floatToIntBits2 = ((((((((((((((((((((((((Float.floatToIntBits(this.I) + ((((((Float.floatToIntBits(this.F) + ((((((((((((((((hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.u) * 31) + ((int) this.y)) * 31) + this.A) * 31) + this.B) * 31) + this.C) * 31) + this.D) * 31) + this.E) * 31)) * 31) + this.G) * 31) + (this.H ? 1 : 0)) * 31)) * 31) + this.K) * 31) + this.M) * 31) + this.N) * 31) + this.O) * 31) + this.P) * 31) + this.Q) * 31) + this.R) * 31) + this.S) * 31) + this.T) * 31) + this.V) * 31) + this.W) * 31) + this.X;
        this.Y = floatToIntBits2;
        return floatToIntBits2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.s);
        sb.append(", ");
        sb.append(this.t);
        sb.append(", ");
        sb.append(this.l);
        sb.append(", ");
        sb.append(this.k);
        sb.append(", ");
        sb.append(this.d);
        sb.append(", [");
        sb.append(this.A);
        sb.append(", ");
        sb.append(this.B);
        sb.append(", ");
        sb.append(this.F);
        sb.append(", ");
        sb.append(this.L);
        sb.append("], [");
        sb.append(this.N);
        sb.append(", ");
        sb.append(this.O);
        sb.append(", ");
        return mob.k(sb, this.P, "])");
    }
}
