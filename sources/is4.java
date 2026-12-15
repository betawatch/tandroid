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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class is4 {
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
    public static final is4 Z = new is4(new hs4());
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
    public final no2 L;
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
    public final zu5 c;
    public final String d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final lm7 m;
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
    public final hu3 x;
    public final long y;
    public final boolean z;

    static {
        String str = pmc.a;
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

    public is4(hs4 hs4Var) {
        boolean z;
        String str;
        this.a = hs4Var.a;
        String U = pmc.U(hs4Var.d);
        this.d = U;
        if (hs4Var.c.isEmpty() && hs4Var.b != null) {
            this.c = zu5.u(new l56(U, hs4Var.b));
            this.b = hs4Var.b;
        } else if (hs4Var.c.isEmpty() || hs4Var.b != null) {
            if (!hs4Var.c.isEmpty() || hs4Var.b != null) {
                for (int i = 0; i < hs4Var.c.size(); i++) {
                    if (!((l56) hs4Var.c.get(i)).b.equals(hs4Var.b)) {
                    }
                }
                z = false;
                m7f.p(z);
                this.c = hs4Var.c;
                this.b = hs4Var.b;
            }
            z = true;
            m7f.p(z);
            this.c = hs4Var.c;
            this.b = hs4Var.b;
        } else {
            zu5 zu5Var = hs4Var.c;
            this.c = zu5Var;
            int size = zu5Var.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    str = ((l56) zu5Var.get(0)).b;
                    break;
                }
                Object obj = zu5Var.get(i2);
                i2++;
                l56 l56Var = (l56) obj;
                if (TextUtils.equals(l56Var.a, U)) {
                    str = l56Var.b;
                    break;
                }
            }
            this.b = str;
        }
        this.e = hs4Var.e;
        m7f.o("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", hs4Var.h == 0 || (hs4Var.f & 32768) != 0);
        this.f = hs4Var.f;
        this.g = hs4Var.g;
        this.h = hs4Var.h;
        int i3 = hs4Var.i;
        this.i = i3;
        int i4 = hs4Var.j;
        this.j = i4;
        this.k = i4 != -1 ? i4 : i3;
        this.l = hs4Var.k;
        this.m = hs4Var.l;
        this.n = hs4Var.m;
        this.o = hs4Var.n;
        this.p = hs4Var.o;
        this.q = hs4Var.q;
        this.r = hs4Var.p;
        this.s = hs4Var.r;
        this.t = hs4Var.s;
        this.u = hs4Var.t;
        this.v = hs4Var.u;
        List list = hs4Var.v;
        this.w = list == null ? Collections.EMPTY_LIST : list;
        hu3 hu3Var = hs4Var.w;
        this.x = hu3Var;
        this.y = hs4Var.x;
        this.z = hs4Var.y;
        this.A = hs4Var.z;
        this.B = hs4Var.A;
        this.C = hs4Var.B;
        this.D = hs4Var.C;
        this.E = hs4Var.D;
        this.F = hs4Var.E;
        int i5 = hs4Var.F;
        this.G = i5 == -1 ? 0 : i5;
        this.H = hs4Var.G;
        float f = hs4Var.H;
        this.I = f == -1.0f ? 1.0f : f;
        this.J = hs4Var.I;
        this.K = hs4Var.J;
        this.L = hs4Var.K;
        this.M = hs4Var.L;
        int i6 = hs4Var.M;
        this.N = i6;
        int i7 = hs4Var.N;
        this.O = i7;
        if (i6 != -1 && i7 != -1) {
            if (!(Integer.bitCount(i7) == i6)) {
                trb.b(saf.a("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i6), Integer.valueOf(i7)));
                throw null;
            }
        }
        this.P = hs4Var.O;
        this.Q = hs4Var.P;
        int i8 = hs4Var.Q;
        this.R = i8 == -1 ? 0 : i8;
        int i9 = hs4Var.R;
        this.S = i9 != -1 ? i9 : 0;
        this.T = hs4Var.S;
        this.U = hs4Var.T;
        this.V = hs4Var.U;
        this.W = hs4Var.V;
        int i10 = hs4Var.W;
        if (i10 != 0 || hu3Var == null) {
            this.X = i10;
        } else {
            this.X = 1;
        }
    }

    public static String c(is4 is4Var) {
        float f;
        char c;
        int i;
        String str;
        String str2;
        float f2;
        if (is4Var == null) {
            return "null";
        }
        int i2 = is4Var.e;
        zu5 zu5Var = is4Var.c;
        String str3 = is4Var.d;
        int i3 = is4Var.P;
        int i4 = is4Var.O;
        int i5 = is4Var.N;
        int i6 = is4Var.M;
        int i7 = is4Var.G;
        float f3 = is4Var.F;
        int i8 = is4Var.C;
        no2 no2Var = is4Var.L;
        float f4 = is4Var.I;
        int i9 = is4Var.E;
        int i10 = is4Var.D;
        int i11 = is4Var.B;
        int i12 = is4Var.A;
        hu3 hu3Var = is4Var.x;
        String str4 = is4Var.l;
        float f5 = is4Var.g;
        int i13 = is4Var.k;
        String str5 = is4Var.n;
        String str6 = is4Var.s;
        int i14 = is4Var.f;
        b36 b36Var = new b36(String.valueOf(','));
        StringBuilder r = jo4.r("id=");
        r.append(is4Var.a);
        r.append(", mimeType=");
        r.append(is4Var.t);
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
        if (hu3Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i15 = 0;
            while (i15 < hu3Var.d) {
                UUID uuid = hu3Var.a[i15].b;
                if (uuid.equals(a71.c)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(a71.d)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(a71.f)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(a71.e)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(a71.b)) {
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
            b36Var.c(r, linkedHashSet.iterator());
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
            String str7 = pmc.a;
            r.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (no2Var != null) {
            int i16 = no2Var.f;
            int i17 = no2Var.e;
            if ((i17 != -1 && i16 != -1) || no2Var.d()) {
                r.append(", color=");
                if (no2Var.d()) {
                    String b = no2.b(no2Var.a);
                    String a = no2.a(no2Var.b);
                    String c2 = no2.c(no2Var.c);
                    String str8 = pmc.a;
                    Locale locale = Locale.US;
                    str2 = o40.k(b, "/", a, "/", c2);
                } else {
                    str2 = "NA/NA/NA";
                }
                r.append(str2 + "/" + ((i17 == -1 || i16 == -1) ? "NA/NA" : jo4.m(i17, i16, "/")));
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
        if (is4Var.H) {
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
        if (!zu5Var.isEmpty()) {
            r.append(", labels=[");
            b36Var.c(r, a4f.b(zu5Var, new y41((byte) 7)).iterator());
            r.append("]");
        }
        if (i2 != 0) {
            r.append(", selectionFlags=[");
            String str9 = pmc.a;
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
            b36Var.c(r, arrayList.iterator());
            r.append("]");
        }
        if (i14 != 0) {
            r.append(", roleFlags=[");
            String str10 = pmc.a;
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
            b36Var.c(r, arrayList2.iterator());
            r.append("]");
        } else {
            i = i14;
        }
        if ((i & 32768) != 0) {
            r.append(", auxiliaryTrackType=");
            int i18 = is4Var.h;
            String str11 = pmc.a;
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
                    trb.b("Unsupported auxiliary track type");
                    return null;
                }
                str = "depth metadata";
            }
            r.append(str);
        }
        return r.toString();
    }

    public final hs4 a() {
        hs4 hs4Var = new hs4();
        hs4Var.a = this.a;
        hs4Var.b = this.b;
        hs4Var.c = this.c;
        hs4Var.d = this.d;
        hs4Var.e = this.e;
        hs4Var.f = this.f;
        hs4Var.g = this.g;
        hs4Var.i = this.i;
        hs4Var.j = this.j;
        hs4Var.k = this.l;
        hs4Var.l = this.m;
        hs4Var.m = this.n;
        hs4Var.r = this.s;
        hs4Var.s = this.t;
        hs4Var.t = this.u;
        hs4Var.u = this.v;
        hs4Var.v = this.w;
        hs4Var.w = this.x;
        hs4Var.x = this.y;
        hs4Var.y = this.z;
        hs4Var.z = this.A;
        hs4Var.A = this.B;
        hs4Var.B = this.C;
        hs4Var.C = this.D;
        hs4Var.D = this.E;
        hs4Var.E = this.F;
        hs4Var.F = this.G;
        hs4Var.G = this.H;
        hs4Var.H = this.I;
        hs4Var.I = this.J;
        hs4Var.J = this.K;
        hs4Var.K = this.L;
        hs4Var.L = this.M;
        hs4Var.M = this.N;
        hs4Var.N = this.O;
        hs4Var.O = this.P;
        hs4Var.P = this.Q;
        hs4Var.Q = this.R;
        hs4Var.R = this.S;
        hs4Var.S = this.T;
        hs4Var.T = this.U;
        hs4Var.U = this.V;
        hs4Var.V = this.W;
        hs4Var.W = this.X;
        hs4Var.n = this.o;
        hs4Var.o = this.p;
        hs4Var.q = this.q;
        hs4Var.p = this.r;
        return hs4Var;
    }

    public final boolean b(is4 is4Var) {
        List list = this.w;
        if (list.size() != is4Var.w.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) is4Var.w.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final is4 d(is4 is4Var) {
        String str;
        zu5 zu5Var;
        String str2;
        int i;
        float f;
        if (this == is4Var) {
            return this;
        }
        int h = um7.h(this.t);
        String str3 = is4Var.a;
        float f2 = is4Var.g;
        int i2 = is4Var.V;
        int i3 = is4Var.W;
        String str4 = is4Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        zu5 zu5Var2 = (!is4Var.c.isEmpty() ? is4Var : this).c;
        if ((h != 3 && h != 1) || (str = is4Var.d) == null) {
            str = this.d;
        }
        int i4 = this.i;
        if (i4 == -1) {
            i4 = is4Var.i;
        }
        int i5 = this.j;
        if (i5 == -1) {
            i5 = is4Var.j;
        }
        String str5 = this.l;
        if (str5 == null) {
            String w = pmc.w(h, is4Var.l);
            if (pmc.e0(w).length == 1) {
                str5 = w;
            }
        }
        String str6 = this.n;
        if (str6 == null) {
            str6 = is4Var.n;
        }
        lm7 lm7Var = is4Var.m;
        lm7 lm7Var2 = this.m;
        if (lm7Var2 != null) {
            lm7Var = lm7Var2.b(lm7Var);
        }
        float f3 = this.F;
        if (f3 == -1.0f) {
            zu5Var = zu5Var2;
            if (h == 2) {
                f3 = is4Var.F;
            }
        } else {
            zu5Var = zu5Var2;
        }
        int i6 = this.e | is4Var.e;
        int i7 = this.f | is4Var.f;
        hu3 hu3Var = is4Var.x;
        ArrayList arrayList = new ArrayList();
        if (hu3Var != null) {
            String str7 = hu3Var.c;
            gu3[] gu3VarArr = hu3Var.a;
            int length = gu3VarArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8;
                gu3 gu3Var = gu3VarArr[i9];
                int i10 = length;
                if (gu3Var.e != null) {
                    arrayList.add(gu3Var);
                }
                i8 = i9 + 1;
                length = i10;
            }
            str2 = str7;
        } else {
            str2 = null;
        }
        hu3 hu3Var2 = this.x;
        if (hu3Var2 != null) {
            if (str2 == null) {
                str2 = hu3Var2.c;
            }
            int size = arrayList.size();
            gu3[] gu3VarArr2 = hu3Var2.a;
            String str8 = str2;
            int length2 = gu3VarArr2.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i11;
                gu3 gu3Var2 = gu3VarArr2[i12];
                int i13 = length2;
                if (gu3Var2.e != null) {
                    UUID uuid = gu3Var2.b;
                    f = f3;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size) {
                            i = size;
                            arrayList.add(gu3Var2);
                            break;
                        }
                        i = size;
                        if (!((gu3) arrayList.get(i14)).b.equals(uuid)) {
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
        hu3 hu3Var3 = arrayList.isEmpty() ? null : new hu3(str2, arrayList);
        hs4 a = a();
        a.a = str3;
        a.b = str4;
        a.c = zu5.q(zu5Var);
        a.d = str;
        a.e = i6;
        a.f = i7;
        a.g = f2;
        a.i = i4;
        a.j = i5;
        a.k = str5;
        a.l = lm7Var;
        a.m = str6;
        a.w = hu3Var3;
        a.a(f4);
        a.U = i2;
        a.V = i3;
        return new is4(a);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || is4.class != obj.getClass()) {
            return false;
        }
        is4 is4Var = (is4) obj;
        int i2 = this.Y;
        return (i2 == 0 || (i = is4Var.Y) == 0 || i2 == i) && this.e == is4Var.e && this.f == is4Var.f && this.h == is4Var.h && this.i == is4Var.i && this.j == is4Var.j && this.u == is4Var.u && this.y == is4Var.y && this.A == is4Var.A && this.B == is4Var.B && this.C == is4Var.C && this.D == is4Var.D && this.E == is4Var.E && this.G == is4Var.G && this.H == is4Var.H && this.K == is4Var.K && this.M == is4Var.M && this.N == is4Var.N && this.O == is4Var.O && this.P == is4Var.P && this.Q == is4Var.Q && this.R == is4Var.R && this.S == is4Var.S && this.T == is4Var.T && this.V == is4Var.V && this.W == is4Var.W && this.X == is4Var.X && Float.compare(this.F, is4Var.F) == 0 && Float.compare(this.g, is4Var.g) == 0 && Float.compare(this.I, is4Var.I) == 0 && Objects.equals(this.a, is4Var.a) && Objects.equals(this.b, is4Var.b) && this.c.equals(is4Var.c) && Objects.equals(this.l, is4Var.l) && Objects.equals(this.n, is4Var.n) && Objects.equals(this.s, is4Var.s) && Objects.equals(this.t, is4Var.t) && Objects.equals(this.d, is4Var.d) && Arrays.equals(this.J, is4Var.J) && Objects.equals(this.m, is4Var.m) && Objects.equals(this.L, is4Var.L) && Objects.equals(this.x, is4Var.x) && b(is4Var);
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
        lm7 lm7Var = this.m;
        int hashCode4 = (hashCode3 + (lm7Var == null ? 0 : lm7Var.hashCode())) * 961;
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
        return qs9.k(sb, this.P, "])");
    }
}
