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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bx4 {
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
    public static final bx4 Z = new bx4(new ax4());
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
    public final kq2 L;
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
    public final r06 c;
    public final String d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final ys7 m;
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
    public final wx3 x;
    public final long y;
    public final boolean z;

    static {
        String str = ufe.a;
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

    public bx4(ax4 ax4Var) {
        boolean z;
        String str;
        this.a = ax4Var.a;
        String Y = ufe.Y(ax4Var.d);
        this.d = Y;
        if (ax4Var.c.isEmpty() && ax4Var.b != null) {
            this.c = r06.u(new qb6(Y, ax4Var.b));
            this.b = ax4Var.b;
        } else if (ax4Var.c.isEmpty() || ax4Var.b != null) {
            if (!ax4Var.c.isEmpty() || ax4Var.b != null) {
                for (int i = 0; i < ax4Var.c.size(); i++) {
                    if (!((qb6) ax4Var.c.get(i)).b.equals(ax4Var.b)) {
                    }
                }
                z = false;
                v2h.q(z);
                this.c = ax4Var.c;
                this.b = ax4Var.b;
            }
            z = true;
            v2h.q(z);
            this.c = ax4Var.c;
            this.b = ax4Var.b;
        } else {
            r06 r06Var = ax4Var.c;
            this.c = r06Var;
            int size = r06Var.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    str = ((qb6) r06Var.get(0)).b;
                    break;
                }
                Object obj = r06Var.get(i2);
                i2++;
                qb6 qb6Var = (qb6) obj;
                if (TextUtils.equals(qb6Var.a, Y)) {
                    str = qb6Var.b;
                    break;
                }
            }
            this.b = str;
        }
        this.e = ax4Var.e;
        v2h.p("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", ax4Var.h == 0 || (ax4Var.f & 32768) != 0);
        this.f = ax4Var.f;
        this.g = ax4Var.g;
        this.h = ax4Var.h;
        int i3 = ax4Var.i;
        this.i = i3;
        int i4 = ax4Var.j;
        this.j = i4;
        this.k = i4 != -1 ? i4 : i3;
        this.l = ax4Var.k;
        this.m = ax4Var.l;
        this.n = ax4Var.m;
        this.o = ax4Var.n;
        this.p = ax4Var.o;
        this.q = ax4Var.q;
        this.r = ax4Var.p;
        this.s = ax4Var.r;
        this.t = ax4Var.s;
        this.u = ax4Var.t;
        this.v = ax4Var.u;
        List list = ax4Var.v;
        this.w = list == null ? Collections.EMPTY_LIST : list;
        wx3 wx3Var = ax4Var.w;
        this.x = wx3Var;
        this.y = ax4Var.x;
        this.z = ax4Var.y;
        this.A = ax4Var.z;
        this.B = ax4Var.A;
        this.C = ax4Var.B;
        this.D = ax4Var.C;
        this.E = ax4Var.D;
        this.F = ax4Var.E;
        int i5 = ax4Var.F;
        this.G = i5 == -1 ? 0 : i5;
        this.H = ax4Var.G;
        float f = ax4Var.H;
        this.I = f == -1.0f ? 1.0f : f;
        this.J = ax4Var.I;
        this.K = ax4Var.J;
        this.L = ax4Var.K;
        this.M = ax4Var.L;
        int i6 = ax4Var.M;
        this.N = i6;
        int i7 = ax4Var.N;
        this.O = i7;
        if (i6 != -1 && i7 != -1) {
            if (!(Integer.bitCount(i7) == i6)) {
                ujd.b(t5h.a("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i6), Integer.valueOf(i7)));
                throw null;
            }
        }
        this.P = ax4Var.O;
        this.Q = ax4Var.P;
        int i8 = ax4Var.Q;
        this.R = i8 == -1 ? 0 : i8;
        int i9 = ax4Var.R;
        this.S = i9 != -1 ? i9 : 0;
        this.T = ax4Var.S;
        this.U = ax4Var.T;
        this.V = ax4Var.U;
        this.W = ax4Var.V;
        int i10 = ax4Var.W;
        if (i10 != 0 || wx3Var == null) {
            this.X = i10;
        } else {
            this.X = 1;
        }
    }

    public static String d(bx4 bx4Var) {
        float f;
        char c;
        int i;
        String str;
        String str2;
        float f2;
        if (bx4Var == null) {
            return "null";
        }
        int i2 = bx4Var.e;
        r06 r06Var = bx4Var.c;
        String str3 = bx4Var.d;
        int i3 = bx4Var.P;
        int i4 = bx4Var.O;
        int i5 = bx4Var.N;
        int i6 = bx4Var.M;
        int i7 = bx4Var.G;
        float f3 = bx4Var.F;
        int i8 = bx4Var.C;
        kq2 kq2Var = bx4Var.L;
        float f4 = bx4Var.I;
        int i9 = bx4Var.E;
        int i10 = bx4Var.D;
        int i11 = bx4Var.B;
        int i12 = bx4Var.A;
        wx3 wx3Var = bx4Var.x;
        String str4 = bx4Var.l;
        float f5 = bx4Var.g;
        int i13 = bx4Var.k;
        String str5 = bx4Var.n;
        String str6 = bx4Var.s;
        int i14 = bx4Var.f;
        cw3 cw3Var = new cw3(String.valueOf(','), (byte) 1);
        StringBuilder s = jl4.s("id=");
        s.append(bx4Var.a);
        s.append(", mimeType=");
        s.append(bx4Var.t);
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
        if (wx3Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i15 = 0;
            while (i15 < wx3Var.d) {
                UUID uuid = wx3Var.a[i15].b;
                if (uuid.equals(k81.c)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(k81.d)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(k81.f)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(k81.e)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(k81.b)) {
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
            cw3Var.a(s, linkedHashSet.iterator());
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
            String str7 = ufe.a;
            s.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (kq2Var != null) {
            int i16 = kq2Var.f;
            int i17 = kq2Var.e;
            if ((i17 != -1 && i16 != -1) || kq2Var.f()) {
                s.append(", color=");
                if (kq2Var.f()) {
                    String c2 = kq2.c(kq2Var.a);
                    String b = kq2.b(kq2Var.b);
                    String e = kq2.e(kq2Var.c);
                    String str8 = ufe.a;
                    Locale locale = Locale.US;
                    str2 = w50.j(c2, "/", b, "/", e);
                } else {
                    str2 = "NA/NA/NA";
                }
                s.append(str2 + "/" + ((i17 == -1 || i16 == -1) ? "NA/NA" : jl4.o(i17, i16, "/")));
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
        if (bx4Var.H) {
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
        if (!r06Var.isEmpty()) {
            s.append(", labels=[");
            cw3Var.a(s, wyg.b(r06Var, new i61((byte) 7)).iterator());
            s.append("]");
        }
        if (i2 != 0) {
            s.append(", selectionFlags=[");
            String str9 = ufe.a;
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
            cw3Var.a(s, arrayList.iterator());
            s.append("]");
        }
        if (i14 != 0) {
            s.append(", roleFlags=[");
            String str10 = ufe.a;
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
            cw3Var.a(s, arrayList2.iterator());
            s.append("]");
        } else {
            i = i14;
        }
        if ((i & 32768) != 0) {
            s.append(", auxiliaryTrackType=");
            int i18 = bx4Var.h;
            String str11 = ufe.a;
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
                    ujd.b("Unsupported auxiliary track type");
                    return null;
                }
                str = "depth metadata";
            }
            s.append(str);
        }
        return s.toString();
    }

    public final ax4 a() {
        ax4 ax4Var = new ax4();
        ax4Var.a = this.a;
        ax4Var.b = this.b;
        ax4Var.c = this.c;
        ax4Var.d = this.d;
        ax4Var.e = this.e;
        ax4Var.f = this.f;
        ax4Var.g = this.g;
        ax4Var.i = this.i;
        ax4Var.j = this.j;
        ax4Var.k = this.l;
        ax4Var.l = this.m;
        ax4Var.m = this.n;
        ax4Var.r = this.s;
        ax4Var.s = this.t;
        ax4Var.t = this.u;
        ax4Var.u = this.v;
        ax4Var.v = this.w;
        ax4Var.w = this.x;
        ax4Var.x = this.y;
        ax4Var.y = this.z;
        ax4Var.z = this.A;
        ax4Var.A = this.B;
        ax4Var.B = this.C;
        ax4Var.C = this.D;
        ax4Var.D = this.E;
        ax4Var.E = this.F;
        ax4Var.F = this.G;
        ax4Var.G = this.H;
        ax4Var.H = this.I;
        ax4Var.I = this.J;
        ax4Var.J = this.K;
        ax4Var.K = this.L;
        ax4Var.L = this.M;
        ax4Var.M = this.N;
        ax4Var.N = this.O;
        ax4Var.O = this.P;
        ax4Var.P = this.Q;
        ax4Var.Q = this.R;
        ax4Var.R = this.S;
        ax4Var.S = this.T;
        ax4Var.T = this.U;
        ax4Var.U = this.V;
        ax4Var.V = this.W;
        ax4Var.W = this.X;
        ax4Var.n = this.o;
        ax4Var.o = this.p;
        ax4Var.q = this.q;
        ax4Var.p = this.r;
        return ax4Var;
    }

    public final int b() {
        int i;
        int i2 = this.A;
        if (i2 == -1 || (i = this.B) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public final boolean c(bx4 bx4Var) {
        List list = this.w;
        if (list.size() != bx4Var.w.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) bx4Var.w.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final bx4 e(bx4 bx4Var) {
        String str;
        r06 r06Var;
        String str2;
        int i;
        float f;
        if (this == bx4Var) {
            return this;
        }
        int h = ht7.h(this.t);
        String str3 = bx4Var.a;
        float f2 = bx4Var.g;
        int i2 = bx4Var.V;
        int i3 = bx4Var.W;
        String str4 = bx4Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        r06 r06Var2 = (!bx4Var.c.isEmpty() ? bx4Var : this).c;
        if ((h != 3 && h != 1) || (str = bx4Var.d) == null) {
            str = this.d;
        }
        int i4 = this.i;
        if (i4 == -1) {
            i4 = bx4Var.i;
        }
        int i5 = this.j;
        if (i5 == -1) {
            i5 = bx4Var.j;
        }
        String str5 = this.l;
        if (str5 == null) {
            String y = ufe.y(h, bx4Var.l);
            if (ufe.j0(y).length == 1) {
                str5 = y;
            }
        }
        String str6 = this.n;
        if (str6 == null) {
            str6 = bx4Var.n;
        }
        ys7 ys7Var = bx4Var.m;
        ys7 ys7Var2 = this.m;
        if (ys7Var2 != null) {
            ys7Var = ys7Var2.b(ys7Var);
        }
        float f3 = this.F;
        if (f3 == -1.0f) {
            r06Var = r06Var2;
            if (h == 2) {
                f3 = bx4Var.F;
            }
        } else {
            r06Var = r06Var2;
        }
        int i6 = this.e | bx4Var.e;
        int i7 = this.f | bx4Var.f;
        wx3 wx3Var = bx4Var.x;
        ArrayList arrayList = new ArrayList();
        if (wx3Var != null) {
            String str7 = wx3Var.c;
            vx3[] vx3VarArr = wx3Var.a;
            int length = vx3VarArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8;
                vx3 vx3Var = vx3VarArr[i9];
                int i10 = length;
                if (vx3Var.e != null) {
                    arrayList.add(vx3Var);
                }
                i8 = i9 + 1;
                length = i10;
            }
            str2 = str7;
        } else {
            str2 = null;
        }
        wx3 wx3Var2 = this.x;
        if (wx3Var2 != null) {
            if (str2 == null) {
                str2 = wx3Var2.c;
            }
            int size = arrayList.size();
            vx3[] vx3VarArr2 = wx3Var2.a;
            String str8 = str2;
            int length2 = vx3VarArr2.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i11;
                vx3 vx3Var2 = vx3VarArr2[i12];
                int i13 = length2;
                if (vx3Var2.e != null) {
                    UUID uuid = vx3Var2.b;
                    f = f3;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size) {
                            i = size;
                            arrayList.add(vx3Var2);
                            break;
                        }
                        i = size;
                        if (!((vx3) arrayList.get(i14)).b.equals(uuid)) {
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
        wx3 wx3Var3 = arrayList.isEmpty() ? null : new wx3(str2, arrayList);
        ax4 a = a();
        a.a = str3;
        a.b = str4;
        a.c = r06.q(r06Var);
        a.d = str;
        a.e = i6;
        a.f = i7;
        a.g = f2;
        a.i = i4;
        a.j = i5;
        a.k = str5;
        a.l = ys7Var;
        a.m = str6;
        a.w = wx3Var3;
        a.a(f4);
        a.U = i2;
        a.V = i3;
        return new bx4(a);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || bx4.class != obj.getClass()) {
            return false;
        }
        bx4 bx4Var = (bx4) obj;
        int i2 = this.Y;
        return (i2 == 0 || (i = bx4Var.Y) == 0 || i2 == i) && this.e == bx4Var.e && this.f == bx4Var.f && this.h == bx4Var.h && this.i == bx4Var.i && this.j == bx4Var.j && this.u == bx4Var.u && this.y == bx4Var.y && this.A == bx4Var.A && this.B == bx4Var.B && this.C == bx4Var.C && this.D == bx4Var.D && this.E == bx4Var.E && this.G == bx4Var.G && this.H == bx4Var.H && this.K == bx4Var.K && this.M == bx4Var.M && this.N == bx4Var.N && this.O == bx4Var.O && this.P == bx4Var.P && this.Q == bx4Var.Q && this.R == bx4Var.R && this.S == bx4Var.S && this.T == bx4Var.T && this.V == bx4Var.V && this.W == bx4Var.W && this.X == bx4Var.X && Float.compare(this.F, bx4Var.F) == 0 && Float.compare(this.g, bx4Var.g) == 0 && Float.compare(this.I, bx4Var.I) == 0 && Objects.equals(this.a, bx4Var.a) && Objects.equals(this.b, bx4Var.b) && this.c.equals(bx4Var.c) && Objects.equals(this.l, bx4Var.l) && Objects.equals(this.n, bx4Var.n) && Objects.equals(this.s, bx4Var.s) && Objects.equals(this.t, bx4Var.t) && Objects.equals(this.d, bx4Var.d) && Arrays.equals(this.J, bx4Var.J) && Objects.equals(this.m, bx4Var.m) && Objects.equals(this.L, bx4Var.L) && Objects.equals(this.x, bx4Var.x) && c(bx4Var);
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
        ys7 ys7Var = this.m;
        int hashCode4 = (hashCode3 + (ys7Var == null ? 0 : ys7Var.hashCode())) * 961;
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
        return uwb.j(sb, this.P, "])");
    }
}
