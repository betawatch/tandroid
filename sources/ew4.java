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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ew4 {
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
    public static final ew4 Z = new ew4(new dw4());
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
    public final rp2 L;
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
    public final uz5 c;
    public final String d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final es7 m;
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
    public final vw3 x;
    public final long y;
    public final boolean z;

    static {
        String str = ovc.a;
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

    public ew4(dw4 dw4Var) {
        boolean z;
        String str;
        this.a = dw4Var.a;
        String Y = ovc.Y(dw4Var.d);
        this.d = Y;
        if (dw4Var.c.isEmpty() && dw4Var.b != null) {
            this.c = uz5.u(new sa6(Y, dw4Var.b));
            this.b = dw4Var.b;
        } else if (dw4Var.c.isEmpty() || dw4Var.b != null) {
            if (!dw4Var.c.isEmpty() || dw4Var.b != null) {
                for (int i = 0; i < dw4Var.c.size(); i++) {
                    if (!((sa6) dw4Var.c.get(i)).b.equals(dw4Var.b)) {
                    }
                }
                z = false;
                nif.q(z);
                this.c = dw4Var.c;
                this.b = dw4Var.b;
            }
            z = true;
            nif.q(z);
            this.c = dw4Var.c;
            this.b = dw4Var.b;
        } else {
            uz5 uz5Var = dw4Var.c;
            this.c = uz5Var;
            int size = uz5Var.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    str = ((sa6) uz5Var.get(0)).b;
                    break;
                }
                Object obj = uz5Var.get(i2);
                i2++;
                sa6 sa6Var = (sa6) obj;
                if (TextUtils.equals(sa6Var.a, Y)) {
                    str = sa6Var.b;
                    break;
                }
            }
            this.b = str;
        }
        this.e = dw4Var.e;
        nif.p("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", dw4Var.h == 0 || (dw4Var.f & 32768) != 0);
        this.f = dw4Var.f;
        this.g = dw4Var.g;
        this.h = dw4Var.h;
        int i3 = dw4Var.i;
        this.i = i3;
        int i4 = dw4Var.j;
        this.j = i4;
        this.k = i4 != -1 ? i4 : i3;
        this.l = dw4Var.k;
        this.m = dw4Var.l;
        this.n = dw4Var.m;
        this.o = dw4Var.n;
        this.p = dw4Var.o;
        this.q = dw4Var.q;
        this.r = dw4Var.p;
        this.s = dw4Var.r;
        this.t = dw4Var.s;
        this.u = dw4Var.t;
        this.v = dw4Var.u;
        List list = dw4Var.v;
        this.w = list == null ? Collections.EMPTY_LIST : list;
        vw3 vw3Var = dw4Var.w;
        this.x = vw3Var;
        this.y = dw4Var.x;
        this.z = dw4Var.y;
        this.A = dw4Var.z;
        this.B = dw4Var.A;
        this.C = dw4Var.B;
        this.D = dw4Var.C;
        this.E = dw4Var.D;
        this.F = dw4Var.E;
        int i5 = dw4Var.F;
        this.G = i5 == -1 ? 0 : i5;
        this.H = dw4Var.G;
        float f = dw4Var.H;
        this.I = f == -1.0f ? 1.0f : f;
        this.J = dw4Var.I;
        this.K = dw4Var.J;
        this.L = dw4Var.K;
        this.M = dw4Var.L;
        int i6 = dw4Var.M;
        this.N = i6;
        int i7 = dw4Var.N;
        this.O = i7;
        if (i6 != -1 && i7 != -1) {
            if (!(Integer.bitCount(i7) == i6)) {
                wzb.b(jlf.a("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i6), Integer.valueOf(i7)));
                throw null;
            }
        }
        this.P = dw4Var.O;
        this.Q = dw4Var.P;
        int i8 = dw4Var.Q;
        this.R = i8 == -1 ? 0 : i8;
        int i9 = dw4Var.R;
        this.S = i9 != -1 ? i9 : 0;
        this.T = dw4Var.S;
        this.U = dw4Var.T;
        this.V = dw4Var.U;
        this.W = dw4Var.V;
        int i10 = dw4Var.W;
        if (i10 != 0 || vw3Var == null) {
            this.X = i10;
        } else {
            this.X = 1;
        }
    }

    public static String d(ew4 ew4Var) {
        float f;
        char c;
        int i;
        String str;
        String str2;
        float f2;
        if (ew4Var == null) {
            return "null";
        }
        int i2 = ew4Var.e;
        uz5 uz5Var = ew4Var.c;
        String str3 = ew4Var.d;
        int i3 = ew4Var.P;
        int i4 = ew4Var.O;
        int i5 = ew4Var.N;
        int i6 = ew4Var.M;
        int i7 = ew4Var.G;
        float f3 = ew4Var.F;
        int i8 = ew4Var.C;
        rp2 rp2Var = ew4Var.L;
        float f4 = ew4Var.I;
        int i9 = ew4Var.E;
        int i10 = ew4Var.D;
        int i11 = ew4Var.B;
        int i12 = ew4Var.A;
        vw3 vw3Var = ew4Var.x;
        String str4 = ew4Var.l;
        float f5 = ew4Var.g;
        int i13 = ew4Var.k;
        String str5 = ew4Var.n;
        String str6 = ew4Var.s;
        int i14 = ew4Var.f;
        ix2 ix2Var = new ix2(String.valueOf(','), (byte) 1);
        StringBuilder s = nk4.s("id=");
        s.append(ew4Var.a);
        s.append(", mimeType=");
        s.append(ew4Var.t);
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
        if (vw3Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i15 = 0;
            while (i15 < vw3Var.d) {
                UUID uuid = vw3Var.a[i15].b;
                if (uuid.equals(r71.c)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(r71.d)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(r71.f)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(r71.e)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(r71.b)) {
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
            ix2Var.a(s, linkedHashSet.iterator());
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
            String str7 = ovc.a;
            s.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (rp2Var != null) {
            int i16 = rp2Var.f;
            int i17 = rp2Var.e;
            if ((i17 != -1 && i16 != -1) || rp2Var.f()) {
                s.append(", color=");
                if (rp2Var.f()) {
                    String c2 = rp2.c(rp2Var.a);
                    String b = rp2.b(rp2Var.b);
                    String e = rp2.e(rp2Var.c);
                    String str8 = ovc.a;
                    Locale locale = Locale.US;
                    str2 = y40.j(c2, "/", b, "/", e);
                } else {
                    str2 = "NA/NA/NA";
                }
                s.append(str2 + "/" + ((i17 == -1 || i16 == -1) ? "NA/NA" : nk4.o(i17, i16, "/")));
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
        if (ew4Var.H) {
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
        if (!uz5Var.isEmpty()) {
            s.append(", labels=[");
            ix2Var.a(s, pef.b(uz5Var, new p51((byte) 7)).iterator());
            s.append("]");
        }
        if (i2 != 0) {
            s.append(", selectionFlags=[");
            String str9 = ovc.a;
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
            ix2Var.a(s, arrayList.iterator());
            s.append("]");
        }
        if (i14 != 0) {
            s.append(", roleFlags=[");
            String str10 = ovc.a;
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
            ix2Var.a(s, arrayList2.iterator());
            s.append("]");
        } else {
            i = i14;
        }
        if ((i & 32768) != 0) {
            s.append(", auxiliaryTrackType=");
            int i18 = ew4Var.h;
            String str11 = ovc.a;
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
                    wzb.b("Unsupported auxiliary track type");
                    return null;
                }
                str = "depth metadata";
            }
            s.append(str);
        }
        return s.toString();
    }

    public final dw4 a() {
        dw4 dw4Var = new dw4();
        dw4Var.a = this.a;
        dw4Var.b = this.b;
        dw4Var.c = this.c;
        dw4Var.d = this.d;
        dw4Var.e = this.e;
        dw4Var.f = this.f;
        dw4Var.g = this.g;
        dw4Var.i = this.i;
        dw4Var.j = this.j;
        dw4Var.k = this.l;
        dw4Var.l = this.m;
        dw4Var.m = this.n;
        dw4Var.r = this.s;
        dw4Var.s = this.t;
        dw4Var.t = this.u;
        dw4Var.u = this.v;
        dw4Var.v = this.w;
        dw4Var.w = this.x;
        dw4Var.x = this.y;
        dw4Var.y = this.z;
        dw4Var.z = this.A;
        dw4Var.A = this.B;
        dw4Var.B = this.C;
        dw4Var.C = this.D;
        dw4Var.D = this.E;
        dw4Var.E = this.F;
        dw4Var.F = this.G;
        dw4Var.G = this.H;
        dw4Var.H = this.I;
        dw4Var.I = this.J;
        dw4Var.J = this.K;
        dw4Var.K = this.L;
        dw4Var.L = this.M;
        dw4Var.M = this.N;
        dw4Var.N = this.O;
        dw4Var.O = this.P;
        dw4Var.P = this.Q;
        dw4Var.Q = this.R;
        dw4Var.R = this.S;
        dw4Var.S = this.T;
        dw4Var.T = this.U;
        dw4Var.U = this.V;
        dw4Var.V = this.W;
        dw4Var.W = this.X;
        dw4Var.n = this.o;
        dw4Var.o = this.p;
        dw4Var.q = this.q;
        dw4Var.p = this.r;
        return dw4Var;
    }

    public final int b() {
        int i;
        int i2 = this.A;
        if (i2 == -1 || (i = this.B) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public final boolean c(ew4 ew4Var) {
        List list = this.w;
        if (list.size() != ew4Var.w.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) ew4Var.w.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final ew4 e(ew4 ew4Var) {
        String str;
        uz5 uz5Var;
        String str2;
        int i;
        float f;
        if (this == ew4Var) {
            return this;
        }
        int h = ns7.h(this.t);
        String str3 = ew4Var.a;
        float f2 = ew4Var.g;
        int i2 = ew4Var.V;
        int i3 = ew4Var.W;
        String str4 = ew4Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        uz5 uz5Var2 = (!ew4Var.c.isEmpty() ? ew4Var : this).c;
        if ((h != 3 && h != 1) || (str = ew4Var.d) == null) {
            str = this.d;
        }
        int i4 = this.i;
        if (i4 == -1) {
            i4 = ew4Var.i;
        }
        int i5 = this.j;
        if (i5 == -1) {
            i5 = ew4Var.j;
        }
        String str5 = this.l;
        if (str5 == null) {
            String y = ovc.y(h, ew4Var.l);
            if (ovc.j0(y).length == 1) {
                str5 = y;
            }
        }
        String str6 = this.n;
        if (str6 == null) {
            str6 = ew4Var.n;
        }
        es7 es7Var = ew4Var.m;
        es7 es7Var2 = this.m;
        if (es7Var2 != null) {
            es7Var = es7Var2.b(es7Var);
        }
        float f3 = this.F;
        if (f3 == -1.0f) {
            uz5Var = uz5Var2;
            if (h == 2) {
                f3 = ew4Var.F;
            }
        } else {
            uz5Var = uz5Var2;
        }
        int i6 = this.e | ew4Var.e;
        int i7 = this.f | ew4Var.f;
        vw3 vw3Var = ew4Var.x;
        ArrayList arrayList = new ArrayList();
        if (vw3Var != null) {
            String str7 = vw3Var.c;
            uw3[] uw3VarArr = vw3Var.a;
            int length = uw3VarArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8;
                uw3 uw3Var = uw3VarArr[i9];
                int i10 = length;
                if (uw3Var.e != null) {
                    arrayList.add(uw3Var);
                }
                i8 = i9 + 1;
                length = i10;
            }
            str2 = str7;
        } else {
            str2 = null;
        }
        vw3 vw3Var2 = this.x;
        if (vw3Var2 != null) {
            if (str2 == null) {
                str2 = vw3Var2.c;
            }
            int size = arrayList.size();
            uw3[] uw3VarArr2 = vw3Var2.a;
            String str8 = str2;
            int length2 = uw3VarArr2.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i11;
                uw3 uw3Var2 = uw3VarArr2[i12];
                int i13 = length2;
                if (uw3Var2.e != null) {
                    UUID uuid = uw3Var2.b;
                    f = f3;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size) {
                            i = size;
                            arrayList.add(uw3Var2);
                            break;
                        }
                        i = size;
                        if (!((uw3) arrayList.get(i14)).b.equals(uuid)) {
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
        vw3 vw3Var3 = arrayList.isEmpty() ? null : new vw3(str2, arrayList);
        dw4 a = a();
        a.a = str3;
        a.b = str4;
        a.c = uz5.q(uz5Var);
        a.d = str;
        a.e = i6;
        a.f = i7;
        a.g = f2;
        a.i = i4;
        a.j = i5;
        a.k = str5;
        a.l = es7Var;
        a.m = str6;
        a.w = vw3Var3;
        a.a(f4);
        a.U = i2;
        a.V = i3;
        return new ew4(a);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || ew4.class != obj.getClass()) {
            return false;
        }
        ew4 ew4Var = (ew4) obj;
        int i2 = this.Y;
        return (i2 == 0 || (i = ew4Var.Y) == 0 || i2 == i) && this.e == ew4Var.e && this.f == ew4Var.f && this.h == ew4Var.h && this.i == ew4Var.i && this.j == ew4Var.j && this.u == ew4Var.u && this.y == ew4Var.y && this.A == ew4Var.A && this.B == ew4Var.B && this.C == ew4Var.C && this.D == ew4Var.D && this.E == ew4Var.E && this.G == ew4Var.G && this.H == ew4Var.H && this.K == ew4Var.K && this.M == ew4Var.M && this.N == ew4Var.N && this.O == ew4Var.O && this.P == ew4Var.P && this.Q == ew4Var.Q && this.R == ew4Var.R && this.S == ew4Var.S && this.T == ew4Var.T && this.V == ew4Var.V && this.W == ew4Var.W && this.X == ew4Var.X && Float.compare(this.F, ew4Var.F) == 0 && Float.compare(this.g, ew4Var.g) == 0 && Float.compare(this.I, ew4Var.I) == 0 && Objects.equals(this.a, ew4Var.a) && Objects.equals(this.b, ew4Var.b) && this.c.equals(ew4Var.c) && Objects.equals(this.l, ew4Var.l) && Objects.equals(this.n, ew4Var.n) && Objects.equals(this.s, ew4Var.s) && Objects.equals(this.t, ew4Var.t) && Objects.equals(this.d, ew4Var.d) && Arrays.equals(this.J, ew4Var.J) && Objects.equals(this.m, ew4Var.m) && Objects.equals(this.L, ew4Var.L) && Objects.equals(this.x, ew4Var.x) && c(ew4Var);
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
        es7 es7Var = this.m;
        int hashCode4 = (hashCode3 + (es7Var == null ? 0 : es7Var.hashCode())) * 961;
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
        return cyb.h(sb, this.P, "])");
    }
}
