// default package

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class f67 {
    public static final f67 M = new f67(new d67());
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final String R;
    public static final String S;
    public static final String T;
    public static final String U;
    public static final String V;
    public static final String W;
    public static final String X;
    public static final String Y;
    public static final String Z;
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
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
    public final CharSequence A;
    public final CharSequence B;
    public final CharSequence C;
    public final CharSequence D;
    public final Integer E;
    public final Integer F;
    public final CharSequence G;
    public final CharSequence H;
    public final CharSequence I;
    public final Integer J;
    public final Bundle K;
    public final r06 L;
    public final CharSequence a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final CharSequence e;
    public final CharSequence f;
    public final CharSequence g;
    public final Long h;
    public final ij9 i;
    public final ij9 j;
    public final byte[] k;
    public e61 l;
    public final Integer m;
    public final Uri n;
    public final Integer o;
    public final Integer p;
    public final Integer q;
    public final Boolean r;
    public final Boolean s;
    public final Integer t;
    public final Integer u;
    public final Integer v;
    public final Integer w;
    public final Integer x;
    public final Integer y;
    public final Integer z;

    static {
        String str = ufe.a;
        N = "0";
        O = "1";
        P = "2";
        Q = "3";
        R = "4";
        S = "5";
        T = "6";
        U = "8";
        V = "9";
        W = "a";
        X = "b";
        Y = "c";
        Z = "d";
        a0 = "e";
        b0 = "f";
        c0 = "g";
        d0 = "h";
        e0 = "i";
        f0 = "j";
        g0 = "k";
        h0 = "l";
        i0 = "m";
        j0 = "n";
        k0 = "o";
        l0 = "p";
        m0 = "q";
        n0 = "r";
        o0 = "s";
        p0 = "t";
        q0 = "u";
        r0 = "v";
        s0 = "w";
        t0 = "x";
        u0 = "y";
        v0 = "z";
        w0 = "rs";
    }

    public f67(d67 d67Var) {
        Boolean bool = d67Var.r;
        Integer num = d67Var.q;
        Integer num2 = d67Var.I;
        int i = 1;
        int i2 = 0;
        if (bool != null) {
            if (!bool.booleanValue()) {
                num = -1;
            } else if (num == null || num.intValue() == -1) {
                if (num2 != null) {
                    switch (num2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                            break;
                        case 20:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case q28.S /* 30 */:
                        default:
                            i = 0;
                            break;
                        case 21:
                            i = 2;
                            break;
                        case 22:
                            i = 3;
                            break;
                        case 23:
                            i = 4;
                            break;
                        case 24:
                            i = 5;
                            break;
                        case 25:
                            i = 6;
                            break;
                    }
                    i2 = i;
                }
                num = Integer.valueOf(i2);
            }
        } else if (num != null) {
            boolean z = num.intValue() != -1;
            bool = Boolean.valueOf(z);
            if (z && num2 == null) {
                switch (num.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i2 = 21;
                        break;
                    case 3:
                        i2 = 22;
                        break;
                    case 4:
                        i2 = 23;
                        break;
                    case 5:
                        i2 = 24;
                        break;
                    case 6:
                        i2 = 25;
                        break;
                    default:
                        i2 = 20;
                        break;
                }
                num2 = Integer.valueOf(i2);
            }
        }
        this.a = d67Var.a;
        this.b = d67Var.b;
        this.c = d67Var.c;
        this.d = d67Var.d;
        this.e = d67Var.e;
        this.f = d67Var.f;
        this.g = d67Var.g;
        this.h = d67Var.h;
        this.i = d67Var.i;
        this.j = d67Var.j;
        this.k = d67Var.k;
        this.l = d67Var.l;
        this.m = d67Var.m;
        this.n = d67Var.n;
        this.o = d67Var.o;
        this.p = d67Var.p;
        this.q = num;
        this.r = bool;
        this.s = d67Var.s;
        Integer num3 = d67Var.t;
        this.t = num3;
        this.u = num3;
        this.v = d67Var.u;
        this.w = d67Var.v;
        this.x = d67Var.w;
        this.y = d67Var.x;
        this.z = d67Var.y;
        this.A = d67Var.z;
        this.B = d67Var.A;
        this.C = d67Var.B;
        this.D = d67Var.C;
        this.E = d67Var.D;
        this.F = d67Var.E;
        this.G = d67Var.F;
        this.H = d67Var.G;
        this.I = d67Var.H;
        this.J = num2;
        this.L = d67Var.K;
        this.K = d67Var.J;
    }

    public static f67 b(int i, Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        d67 d67Var = new d67();
        d67Var.a = bundle.getCharSequence(N);
        d67Var.b = bundle.getCharSequence(O);
        d67Var.c = bundle.getCharSequence(P);
        d67Var.d = bundle.getCharSequence(Q);
        d67Var.e = bundle.getCharSequence(R);
        d67Var.f = bundle.getCharSequence(S);
        d67Var.g = bundle.getCharSequence(T);
        d67Var.n = (Uri) bundle.getParcelable(X);
        d67Var.z = bundle.getCharSequence(i0);
        d67Var.A = bundle.getCharSequence(j0);
        d67Var.B = bundle.getCharSequence(k0);
        d67Var.C = bundle.getCharSequence(v0);
        d67Var.F = bundle.getCharSequence(n0);
        d67Var.G = bundle.getCharSequence(o0);
        d67Var.H = bundle.getCharSequence(q0);
        d67Var.J = ufe.p(bundle.getBundle(w0));
        String str = W;
        if (bundle.containsKey(str)) {
            String str2 = p0;
            byte[] bArr = null;
            Integer valueOf = bundle.containsKey(str2) ? Integer.valueOf(bundle.getInt(str2)) : null;
            if (i >= 9) {
                Bundle bundle4 = bundle.getBundle(str);
                if (bundle4 != null) {
                    IBinder binder = bundle4.getBinder(e61.e);
                    if (binder != null) {
                        if (binder instanceof b61) {
                            int i2 = b61.b;
                            bArr = ((b61) binder).a.a;
                        } else if (Build.VERSION.SDK_INT < 27 || (bArr = c61.b(bundle4)) == null) {
                            bArr = d61.a(bundle4);
                        }
                    }
                    d67Var.b(bArr, valueOf);
                }
            } else {
                d67Var.b(bundle.getByteArray(str), valueOf);
            }
        }
        String str3 = U;
        if (bundle.containsKey(str3) && (bundle3 = bundle.getBundle(str3)) != null) {
            d67Var.i = ij9.a(bundle3);
        }
        String str4 = V;
        if (bundle.containsKey(str4) && (bundle2 = bundle.getBundle(str4)) != null) {
            d67Var.j = ij9.a(bundle2);
        }
        String str5 = t0;
        if (bundle.containsKey(str5)) {
            long j = bundle.getLong(str5);
            Long valueOf2 = Long.valueOf(j);
            v2h.f(j >= 0);
            d67Var.h = valueOf2;
        }
        String str6 = Y;
        if (bundle.containsKey(str6)) {
            d67Var.o = Integer.valueOf(bundle.getInt(str6));
        }
        String str7 = Z;
        if (bundle.containsKey(str7)) {
            d67Var.p = Integer.valueOf(bundle.getInt(str7));
        }
        String str8 = a0;
        if (bundle.containsKey(str8)) {
            d67Var.q = Integer.valueOf(bundle.getInt(str8));
        }
        String str9 = s0;
        if (bundle.containsKey(str9)) {
            d67Var.r = Boolean.valueOf(bundle.getBoolean(str9));
        }
        String str10 = b0;
        if (bundle.containsKey(str10)) {
            d67Var.s = Boolean.valueOf(bundle.getBoolean(str10));
        }
        String str11 = c0;
        if (bundle.containsKey(str11)) {
            d67Var.t = Integer.valueOf(bundle.getInt(str11));
        }
        String str12 = d0;
        if (bundle.containsKey(str12)) {
            d67Var.u = Integer.valueOf(bundle.getInt(str12));
        }
        String str13 = e0;
        if (bundle.containsKey(str13)) {
            d67Var.v = Integer.valueOf(bundle.getInt(str13));
        }
        String str14 = f0;
        if (bundle.containsKey(str14)) {
            d67Var.w = Integer.valueOf(bundle.getInt(str14));
        }
        String str15 = g0;
        if (bundle.containsKey(str15)) {
            d67Var.x = Integer.valueOf(bundle.getInt(str15));
        }
        String str16 = h0;
        if (bundle.containsKey(str16)) {
            d67Var.y = Integer.valueOf(bundle.getInt(str16));
        }
        String str17 = l0;
        if (bundle.containsKey(str17)) {
            d67Var.D = Integer.valueOf(bundle.getInt(str17));
        }
        String str18 = m0;
        if (bundle.containsKey(str18)) {
            d67Var.E = Integer.valueOf(bundle.getInt(str18));
        }
        String str19 = r0;
        if (bundle.containsKey(str19)) {
            d67Var.I = Integer.valueOf(bundle.getInt(str19));
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList(u0);
        if (stringArrayList != null) {
            d67Var.K = r06.q(stringArrayList);
        }
        return new f67(d67Var);
    }

    public final d67 a() {
        d67 d67Var = new d67();
        d67Var.a = this.a;
        d67Var.b = this.b;
        d67Var.c = this.c;
        d67Var.d = this.d;
        d67Var.e = this.e;
        d67Var.f = this.f;
        d67Var.g = this.g;
        d67Var.h = this.h;
        d67Var.i = this.i;
        d67Var.j = this.j;
        d67Var.k = this.k;
        d67Var.l = this.l;
        d67Var.m = this.m;
        d67Var.n = this.n;
        d67Var.o = this.o;
        d67Var.p = this.p;
        d67Var.q = this.q;
        d67Var.r = this.r;
        d67Var.s = this.s;
        d67Var.t = this.u;
        d67Var.u = this.v;
        d67Var.v = this.w;
        d67Var.w = this.x;
        d67Var.x = this.y;
        d67Var.y = this.z;
        d67Var.z = this.A;
        d67Var.A = this.B;
        d67Var.B = this.C;
        d67Var.D = this.E;
        d67Var.C = this.D;
        d67Var.E = this.F;
        d67Var.F = this.G;
        d67Var.G = this.H;
        d67Var.H = this.I;
        d67Var.I = this.J;
        d67Var.K = this.L;
        d67Var.J = this.K;
        return d67Var;
    }

    public final Bundle c(int i) {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.a;
        if (charSequence != null) {
            bundle.putCharSequence(N, charSequence);
        }
        CharSequence charSequence2 = this.b;
        if (charSequence2 != null) {
            bundle.putCharSequence(O, charSequence2);
        }
        CharSequence charSequence3 = this.c;
        if (charSequence3 != null) {
            bundle.putCharSequence(P, charSequence3);
        }
        CharSequence charSequence4 = this.d;
        if (charSequence4 != null) {
            bundle.putCharSequence(Q, charSequence4);
        }
        CharSequence charSequence5 = this.e;
        if (charSequence5 != null) {
            bundle.putCharSequence(R, charSequence5);
        }
        CharSequence charSequence6 = this.f;
        if (charSequence6 != null) {
            bundle.putCharSequence(S, charSequence6);
        }
        CharSequence charSequence7 = this.g;
        if (charSequence7 != null) {
            bundle.putCharSequence(T, charSequence7);
        }
        Long l = this.h;
        if (l != null) {
            bundle.putLong(t0, l.longValue());
        }
        byte[] bArr = this.k;
        if (bArr != null) {
            String str = W;
            if (i >= 9) {
                e61 e61Var = this.l;
                if (e61Var == null) {
                    e61Var = new e61(bArr);
                    this.l = e61Var;
                }
                byte[] bArr2 = e61Var.a;
                Bundle bundle2 = new Bundle();
                bundle2.putBinder(e61.e, e61Var.b);
                if (Build.VERSION.SDK_INT >= 27 && bArr2.length > 0) {
                    c61 c61Var = e61Var.c;
                    if (c61Var == null) {
                        c61Var = c61.a(bArr2);
                        e61Var.c = c61Var;
                    }
                    if (c61Var != null) {
                        bundle2.putParcelable(e61.f, c61Var.a);
                        bundle.putBundle(str, bundle2);
                    }
                }
                d61 d61Var = e61Var.d;
                if (d61Var == null) {
                    d61Var = new d61(bArr2);
                    e61Var.d = d61Var;
                }
                int i2 = d61.b;
                bundle2.putBinder(e61.g, d61Var.a);
                bundle.putBundle(str, bundle2);
            } else if (bArr.length <= 500000) {
                bundle.putByteArray(str, bArr);
            }
        }
        Uri uri = this.n;
        if (uri != null) {
            bundle.putParcelable(X, uri);
        }
        CharSequence charSequence8 = this.A;
        if (charSequence8 != null) {
            bundle.putCharSequence(i0, charSequence8);
        }
        CharSequence charSequence9 = this.B;
        if (charSequence9 != null) {
            bundle.putCharSequence(j0, charSequence9);
        }
        CharSequence charSequence10 = this.C;
        if (charSequence10 != null) {
            bundle.putCharSequence(k0, charSequence10);
        }
        CharSequence charSequence11 = this.G;
        if (charSequence11 != null) {
            bundle.putCharSequence(n0, charSequence11);
        }
        CharSequence charSequence12 = this.H;
        if (charSequence12 != null) {
            bundle.putCharSequence(o0, charSequence12);
        }
        CharSequence charSequence13 = this.I;
        if (charSequence13 != null) {
            bundle.putCharSequence(q0, charSequence13);
        }
        ij9 ij9Var = this.i;
        if (ij9Var != null) {
            bundle.putBundle(U, ij9Var.c());
        }
        ij9 ij9Var2 = this.j;
        if (ij9Var2 != null) {
            bundle.putBundle(V, ij9Var2.c());
        }
        Integer num = this.o;
        if (num != null) {
            bundle.putInt(Y, num.intValue());
        }
        Integer num2 = this.p;
        if (num2 != null) {
            bundle.putInt(Z, num2.intValue());
        }
        Integer num3 = this.q;
        if (num3 != null) {
            bundle.putInt(a0, num3.intValue());
        }
        Boolean bool = this.r;
        if (bool != null) {
            bundle.putBoolean(s0, bool.booleanValue());
        }
        Boolean bool2 = this.s;
        if (bool2 != null) {
            bundle.putBoolean(b0, bool2.booleanValue());
        }
        Integer num4 = this.u;
        if (num4 != null) {
            bundle.putInt(c0, num4.intValue());
        }
        Integer num5 = this.v;
        if (num5 != null) {
            bundle.putInt(d0, num5.intValue());
        }
        Integer num6 = this.w;
        if (num6 != null) {
            bundle.putInt(e0, num6.intValue());
        }
        Integer num7 = this.x;
        if (num7 != null) {
            bundle.putInt(f0, num7.intValue());
        }
        Integer num8 = this.y;
        if (num8 != null) {
            bundle.putInt(g0, num8.intValue());
        }
        Integer num9 = this.z;
        if (num9 != null) {
            bundle.putInt(h0, num9.intValue());
        }
        Integer num10 = this.E;
        if (num10 != null) {
            bundle.putInt(l0, num10.intValue());
        }
        CharSequence charSequence14 = this.D;
        if (charSequence14 != null) {
            bundle.putCharSequence(v0, charSequence14);
        }
        Integer num11 = this.F;
        if (num11 != null) {
            bundle.putInt(m0, num11.intValue());
        }
        Integer num12 = this.m;
        if (num12 != null) {
            bundle.putInt(p0, num12.intValue());
        }
        Integer num13 = this.J;
        if (num13 != null) {
            bundle.putInt(r0, num13.intValue());
        }
        r06 r06Var = this.L;
        if (!r06Var.isEmpty()) {
            bundle.putStringArrayList(u0, new ArrayList<>(r06Var));
        }
        Bundle bundle3 = this.K;
        if (bundle3 != null) {
            bundle.putBundle(w0, bundle3);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f67.class == obj.getClass()) {
            f67 f67Var = (f67) obj;
            if (TextUtils.equals(this.a, f67Var.a) && TextUtils.equals(this.b, f67Var.b) && TextUtils.equals(this.c, f67Var.c) && TextUtils.equals(this.d, f67Var.d) && TextUtils.equals(this.e, f67Var.e) && TextUtils.equals(this.f, f67Var.f) && TextUtils.equals(this.g, f67Var.g) && Objects.equals(this.h, f67Var.h) && Objects.equals(this.i, f67Var.i) && Objects.equals(this.j, f67Var.j) && Arrays.equals(this.k, f67Var.k) && Objects.equals(this.m, f67Var.m) && Objects.equals(this.n, f67Var.n) && Objects.equals(this.o, f67Var.o) && Objects.equals(this.p, f67Var.p) && Objects.equals(this.q, f67Var.q) && Objects.equals(this.r, f67Var.r) && Objects.equals(this.s, f67Var.s) && Objects.equals(this.u, f67Var.u) && Objects.equals(this.v, f67Var.v) && Objects.equals(this.w, f67Var.w) && Objects.equals(this.x, f67Var.x) && Objects.equals(this.y, f67Var.y) && Objects.equals(this.z, f67Var.z) && TextUtils.equals(this.A, f67Var.A) && TextUtils.equals(this.B, f67Var.B) && TextUtils.equals(this.C, f67Var.C) && TextUtils.equals(this.D, f67Var.D) && Objects.equals(this.E, f67Var.E) && Objects.equals(this.F, f67Var.F) && TextUtils.equals(this.G, f67Var.G) && TextUtils.equals(this.H, f67Var.H) && TextUtils.equals(this.I, f67Var.I) && Objects.equals(this.J, f67Var.J) && Objects.equals(this.L, f67Var.L)) {
                if ((this.K == null) == (f67Var.K == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, Integer.valueOf(Arrays.hashCode(this.k)), this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, Boolean.valueOf(this.K == null), this.L);
    }
}
