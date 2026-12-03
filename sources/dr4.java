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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class dr4 {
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
    public static final dr4 Z = new dr4(new cr4());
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
    public final sn2 L;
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
    public final js5 c;
    public final String d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final ak7 m;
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
    public final it3 x;
    public final long y;
    public final boolean z;

    static {
        String str = hic.a;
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

    public dr4(cr4 cr4Var) {
        boolean z;
        String str;
        this.a = cr4Var.a;
        String U = hic.U(cr4Var.d);
        this.d = U;
        if (cr4Var.c.isEmpty() && cr4Var.b != null) {
            this.c = js5.u(new u26(U, cr4Var.b));
            this.b = cr4Var.b;
        } else if (cr4Var.c.isEmpty() || cr4Var.b != null) {
            if (!cr4Var.c.isEmpty() || cr4Var.b != null) {
                for (int i = 0; i < cr4Var.c.size(); i++) {
                    if (!((u26) cr4Var.c.get(i)).b.equals(cr4Var.b)) {
                    }
                }
                z = false;
                w2f.p(z);
                this.c = cr4Var.c;
                this.b = cr4Var.b;
            }
            z = true;
            w2f.p(z);
            this.c = cr4Var.c;
            this.b = cr4Var.b;
        } else {
            js5 js5Var = cr4Var.c;
            this.c = js5Var;
            int size = js5Var.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    str = ((u26) js5Var.get(0)).b;
                    break;
                }
                Object obj = js5Var.get(i2);
                i2++;
                u26 u26Var = (u26) obj;
                if (TextUtils.equals(u26Var.a, U)) {
                    str = u26Var.b;
                    break;
                }
            }
            this.b = str;
        }
        this.e = cr4Var.e;
        w2f.o("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", cr4Var.h == 0 || (cr4Var.f & 32768) != 0);
        this.f = cr4Var.f;
        this.g = cr4Var.g;
        this.h = cr4Var.h;
        int i3 = cr4Var.i;
        this.i = i3;
        int i4 = cr4Var.j;
        this.j = i4;
        this.k = i4 != -1 ? i4 : i3;
        this.l = cr4Var.k;
        this.m = cr4Var.l;
        this.n = cr4Var.m;
        this.o = cr4Var.n;
        this.p = cr4Var.o;
        this.q = cr4Var.q;
        this.r = cr4Var.p;
        this.s = cr4Var.r;
        this.t = cr4Var.s;
        this.u = cr4Var.t;
        this.v = cr4Var.u;
        List list = cr4Var.v;
        this.w = list == null ? Collections.EMPTY_LIST : list;
        it3 it3Var = cr4Var.w;
        this.x = it3Var;
        this.y = cr4Var.x;
        this.z = cr4Var.y;
        this.A = cr4Var.z;
        this.B = cr4Var.A;
        this.C = cr4Var.B;
        this.D = cr4Var.C;
        this.E = cr4Var.D;
        this.F = cr4Var.E;
        int i5 = cr4Var.F;
        this.G = i5 == -1 ? 0 : i5;
        this.H = cr4Var.G;
        float f = cr4Var.H;
        this.I = f == -1.0f ? 1.0f : f;
        this.J = cr4Var.I;
        this.K = cr4Var.J;
        this.L = cr4Var.K;
        this.M = cr4Var.L;
        int i6 = cr4Var.M;
        this.N = i6;
        int i7 = cr4Var.N;
        this.O = i7;
        if (i6 != -1 && i7 != -1) {
            if (!(Integer.bitCount(i7) == i6)) {
                knb.g(b6f.a("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i6), Integer.valueOf(i7)));
                throw null;
            }
        }
        this.P = cr4Var.O;
        this.Q = cr4Var.P;
        int i8 = cr4Var.Q;
        this.R = i8 == -1 ? 0 : i8;
        int i9 = cr4Var.R;
        this.S = i9 != -1 ? i9 : 0;
        this.T = cr4Var.S;
        this.U = cr4Var.T;
        this.V = cr4Var.U;
        this.W = cr4Var.V;
        int i10 = cr4Var.W;
        if (i10 != 0 || it3Var == null) {
            this.X = i10;
        } else {
            this.X = 1;
        }
    }

    public static String c(dr4 dr4Var) {
        float f;
        char c;
        int i;
        String str;
        String str2;
        float f2;
        if (dr4Var == null) {
            return "null";
        }
        int i2 = dr4Var.e;
        js5 js5Var = dr4Var.c;
        String str3 = dr4Var.d;
        int i3 = dr4Var.P;
        int i4 = dr4Var.O;
        int i5 = dr4Var.N;
        int i6 = dr4Var.M;
        int i7 = dr4Var.G;
        float f3 = dr4Var.F;
        int i8 = dr4Var.C;
        sn2 sn2Var = dr4Var.L;
        float f4 = dr4Var.I;
        int i9 = dr4Var.E;
        int i10 = dr4Var.D;
        int i11 = dr4Var.B;
        int i12 = dr4Var.A;
        it3 it3Var = dr4Var.x;
        String str4 = dr4Var.l;
        float f5 = dr4Var.g;
        int i13 = dr4Var.k;
        String str5 = dr4Var.n;
        String str6 = dr4Var.s;
        int i14 = dr4Var.f;
        re3 re3Var = new re3(String.valueOf(','));
        StringBuilder r = jg4.r("id=");
        r.append(dr4Var.a);
        r.append(", mimeType=");
        r.append(dr4Var.t);
        if (str6 != null) {
            r.append(", container=");
            r.append(str6);
        }
        if (str5 != null) {
            r.append(", primaryGroupId=");
            r.append(str5);
        }
        if (i13 != -1) {
            r.append(", bitrate=");
            r.append(i13);
        }
        float f6 = -1.0f;
        if (f5 != -1.0f) {
            r.append(", selectionPriority=");
            r.append(f5);
        }
        if (str4 != null) {
            r.append(", codecs=");
            r.append(str4);
        }
        if (it3Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i15 = 0;
            while (i15 < it3Var.d) {
                UUID uuid = it3Var.a[i15].b;
                if (uuid.equals(m61.c)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(m61.d)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(m61.f)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(m61.e)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(m61.b)) {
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
            r.append(", drm=[");
            re3Var.a(r, linkedHashSet.iterator());
            r.append(']');
        } else {
            f = -1.0f;
            c = 0;
        }
        if (i12 != -1 && i11 != -1) {
            r.append(", res=");
            r.append(i12);
            r.append("x");
            r.append(i11);
        }
        if (i10 != -1 && i9 != -1) {
            r.append(", decRes=");
            r.append(i10);
            r.append("x");
            r.append(i9);
        }
        double d = f4;
        if (Math.copySign(d - 1.0d, 1.0d) > 0.001d && d != 1.0d) {
            Double.isNaN(d);
            r.append(", par=");
            Object[] objArr = new Object[1];
            objArr[c] = Float.valueOf(f4);
            String str7 = hic.a;
            r.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (sn2Var != null) {
            int i16 = sn2Var.f;
            int i17 = sn2Var.e;
            if ((i17 != -1 && i16 != -1) || sn2Var.d()) {
                r.append(", color=");
                if (sn2Var.d()) {
                    String b = sn2.b(sn2Var.a);
                    String a = sn2.a(sn2Var.b);
                    String c2 = sn2.c(sn2Var.c);
                    String str8 = hic.a;
                    Locale locale = Locale.US;
                    str2 = z00.j(b, "/", a, "/", c2);
                } else {
                    str2 = "NA/NA/NA";
                }
                r.append(str2 + "/" + ((i17 == -1 || i16 == -1) ? "NA/NA" : jg4.m(i17, i16, "/")));
            }
        }
        if (i8 != -1) {
            r.append(", pixelFormat=");
            r.append(i8);
        }
        if (f3 != f) {
            r.append(", fps=");
            r.append(f3);
        }
        if (i7 != 0) {
            r.append(", rotation=");
            r.append(i7);
        }
        if (dr4Var.H) {
            r.append(", mirrorHorizontal");
        }
        if (i6 != -1) {
            r.append(", maxSubLayers=");
            r.append(i6);
        }
        if (i5 != -1) {
            r.append(", channels=");
            r.append(i5);
        }
        if (i4 != -1) {
            r.append(", channel_mask=");
            r.append(i4);
        }
        if (i3 != -1) {
            r.append(", sample_rate=");
            r.append(i3);
        }
        if (str3 != null) {
            r.append(", language=");
            r.append(str3);
        }
        if (!js5Var.isEmpty()) {
            r.append(", labels=[");
            re3Var.a(r, kze.b(js5Var, new n41((byte) 7)).iterator());
            r.append("]");
        }
        if (i2 != 0) {
            r.append(", selectionFlags=[");
            String str9 = hic.a;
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
            re3Var.a(r, arrayList.iterator());
            r.append("]");
        }
        if (i14 != 0) {
            r.append(", roleFlags=[");
            String str10 = hic.a;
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
            re3Var.a(r, arrayList2.iterator());
            r.append("]");
        } else {
            i = i14;
        }
        if ((i & 32768) != 0) {
            r.append(", auxiliaryTrackType=");
            int i18 = dr4Var.h;
            String str11 = hic.a;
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
                    knb.g("Unsupported auxiliary track type");
                    return null;
                }
                str = "depth metadata";
            }
            r.append(str);
        }
        return r.toString();
    }

    public final cr4 a() {
        cr4 cr4Var = new cr4();
        cr4Var.a = this.a;
        cr4Var.b = this.b;
        cr4Var.c = this.c;
        cr4Var.d = this.d;
        cr4Var.e = this.e;
        cr4Var.f = this.f;
        cr4Var.g = this.g;
        cr4Var.i = this.i;
        cr4Var.j = this.j;
        cr4Var.k = this.l;
        cr4Var.l = this.m;
        cr4Var.m = this.n;
        cr4Var.r = this.s;
        cr4Var.s = this.t;
        cr4Var.t = this.u;
        cr4Var.u = this.v;
        cr4Var.v = this.w;
        cr4Var.w = this.x;
        cr4Var.x = this.y;
        cr4Var.y = this.z;
        cr4Var.z = this.A;
        cr4Var.A = this.B;
        cr4Var.B = this.C;
        cr4Var.C = this.D;
        cr4Var.D = this.E;
        cr4Var.E = this.F;
        cr4Var.F = this.G;
        cr4Var.G = this.H;
        cr4Var.H = this.I;
        cr4Var.I = this.J;
        cr4Var.J = this.K;
        cr4Var.K = this.L;
        cr4Var.L = this.M;
        cr4Var.M = this.N;
        cr4Var.N = this.O;
        cr4Var.O = this.P;
        cr4Var.P = this.Q;
        cr4Var.Q = this.R;
        cr4Var.R = this.S;
        cr4Var.S = this.T;
        cr4Var.T = this.U;
        cr4Var.U = this.V;
        cr4Var.V = this.W;
        cr4Var.W = this.X;
        cr4Var.n = this.o;
        cr4Var.o = this.p;
        cr4Var.q = this.q;
        cr4Var.p = this.r;
        return cr4Var;
    }

    public final boolean b(dr4 dr4Var) {
        List list = this.w;
        if (list.size() != dr4Var.w.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) dr4Var.w.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final dr4 d(dr4 dr4Var) {
        String str;
        js5 js5Var;
        String str2;
        int i;
        float f;
        if (this == dr4Var) {
            return this;
        }
        int h = jk7.h(this.t);
        String str3 = dr4Var.a;
        float f2 = dr4Var.g;
        int i2 = dr4Var.V;
        int i3 = dr4Var.W;
        String str4 = dr4Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        js5 js5Var2 = (!dr4Var.c.isEmpty() ? dr4Var : this).c;
        if ((h != 3 && h != 1) || (str = dr4Var.d) == null) {
            str = this.d;
        }
        int i4 = this.i;
        if (i4 == -1) {
            i4 = dr4Var.i;
        }
        int i5 = this.j;
        if (i5 == -1) {
            i5 = dr4Var.j;
        }
        String str5 = this.l;
        if (str5 == null) {
            String w = hic.w(h, dr4Var.l);
            if (hic.e0(w).length == 1) {
                str5 = w;
            }
        }
        String str6 = this.n;
        if (str6 == null) {
            str6 = dr4Var.n;
        }
        ak7 ak7Var = dr4Var.m;
        ak7 ak7Var2 = this.m;
        if (ak7Var2 != null) {
            ak7Var = ak7Var2.b(ak7Var);
        }
        float f3 = this.F;
        if (f3 == -1.0f) {
            js5Var = js5Var2;
            if (h == 2) {
                f3 = dr4Var.F;
            }
        } else {
            js5Var = js5Var2;
        }
        int i6 = this.e | dr4Var.e;
        int i7 = this.f | dr4Var.f;
        it3 it3Var = dr4Var.x;
        ArrayList arrayList = new ArrayList();
        if (it3Var != null) {
            String str7 = it3Var.c;
            ht3[] ht3VarArr = it3Var.a;
            int length = ht3VarArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8;
                ht3 ht3Var = ht3VarArr[i9];
                int i10 = length;
                if (ht3Var.e != null) {
                    arrayList.add(ht3Var);
                }
                i8 = i9 + 1;
                length = i10;
            }
            str2 = str7;
        } else {
            str2 = null;
        }
        it3 it3Var2 = this.x;
        if (it3Var2 != null) {
            if (str2 == null) {
                str2 = it3Var2.c;
            }
            int size = arrayList.size();
            ht3[] ht3VarArr2 = it3Var2.a;
            String str8 = str2;
            int length2 = ht3VarArr2.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i11;
                ht3 ht3Var2 = ht3VarArr2[i12];
                int i13 = length2;
                if (ht3Var2.e != null) {
                    UUID uuid = ht3Var2.b;
                    f = f3;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size) {
                            i = size;
                            arrayList.add(ht3Var2);
                            break;
                        }
                        i = size;
                        if (!((ht3) arrayList.get(i14)).b.equals(uuid)) {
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
        it3 it3Var3 = arrayList.isEmpty() ? null : new it3(str2, arrayList);
        cr4 a = a();
        a.a = str3;
        a.b = str4;
        a.c = js5.q(js5Var);
        a.d = str;
        a.e = i6;
        a.f = i7;
        a.g = f2;
        a.i = i4;
        a.j = i5;
        a.k = str5;
        a.l = ak7Var;
        a.m = str6;
        a.w = it3Var3;
        a.a(f4);
        a.U = i2;
        a.V = i3;
        return new dr4(a);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || dr4.class != obj.getClass()) {
            return false;
        }
        dr4 dr4Var = (dr4) obj;
        int i2 = this.Y;
        return (i2 == 0 || (i = dr4Var.Y) == 0 || i2 == i) && this.e == dr4Var.e && this.f == dr4Var.f && this.h == dr4Var.h && this.i == dr4Var.i && this.j == dr4Var.j && this.u == dr4Var.u && this.y == dr4Var.y && this.A == dr4Var.A && this.B == dr4Var.B && this.C == dr4Var.C && this.D == dr4Var.D && this.E == dr4Var.E && this.G == dr4Var.G && this.H == dr4Var.H && this.K == dr4Var.K && this.M == dr4Var.M && this.N == dr4Var.N && this.O == dr4Var.O && this.P == dr4Var.P && this.Q == dr4Var.Q && this.R == dr4Var.R && this.S == dr4Var.S && this.T == dr4Var.T && this.V == dr4Var.V && this.W == dr4Var.W && this.X == dr4Var.X && Float.compare(this.F, dr4Var.F) == 0 && Float.compare(this.g, dr4Var.g) == 0 && Float.compare(this.I, dr4Var.I) == 0 && Objects.equals(this.a, dr4Var.a) && Objects.equals(this.b, dr4Var.b) && this.c.equals(dr4Var.c) && Objects.equals(this.l, dr4Var.l) && Objects.equals(this.n, dr4Var.n) && Objects.equals(this.s, dr4Var.s) && Objects.equals(this.t, dr4Var.t) && Objects.equals(this.d, dr4Var.d) && Arrays.equals(this.J, dr4Var.J) && Objects.equals(this.m, dr4Var.m) && Objects.equals(this.L, dr4Var.L) && Objects.equals(this.x, dr4Var.x) && b(dr4Var);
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
        ak7 ak7Var = this.m;
        int hashCode4 = (hashCode3 + (ak7Var == null ? 0 : ak7Var.hashCode())) * 961;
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
        return dn9.l(sb, this.P, "])");
    }
}
