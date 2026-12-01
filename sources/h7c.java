// default package

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class h7c {
    public static final h7c J = new h7c(new g7c());
    public static final String K;
    public static final String L;
    public static final String M;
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
    public final int A;
    public final boolean B;
    public final int C;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final sr5 H;
    public final as5 I;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final boolean k;
    public final boolean l;
    public final de9 m;
    public final de9 n;
    public final de9 o;
    public final int p;
    public final de9 q;
    public final de9 r;
    public final int s;
    public final int t;
    public final int u;
    public final de9 v;
    public final f7c w;
    public final boolean x;
    public final de9 y;
    public final de9 z;

    static {
        String str = mhc.a;
        K = "1";
        L = "2";
        M = "3";
        N = "4";
        O = "5";
        P = "6";
        Q = "7";
        R = "8";
        S = "9";
        T = "a";
        U = "b";
        V = "c";
        W = "d";
        X = "e";
        Y = "f";
        Z = "g";
        a0 = "h";
        b0 = "i";
        c0 = "j";
        d0 = "k";
        e0 = "l";
        f0 = "m";
        g0 = "n";
        h0 = "o";
        i0 = "p";
        j0 = "q";
        k0 = "r";
        l0 = "s";
        m0 = "t";
        n0 = "u";
        o0 = "v";
        p0 = "w";
        q0 = "x";
        r0 = "y";
        s0 = "z";
        t0 = "10";
        u0 = "11";
        v0 = "12";
    }

    public h7c(g7c g7cVar) {
        this.a = g7cVar.a;
        this.b = g7cVar.b;
        this.c = g7cVar.c;
        this.d = g7cVar.d;
        this.e = g7cVar.e;
        this.f = g7cVar.f;
        this.g = g7cVar.g;
        this.h = g7cVar.h;
        this.i = g7cVar.i;
        this.j = g7cVar.j;
        this.k = g7cVar.k;
        this.l = g7cVar.l;
        this.m = g7cVar.m;
        this.n = g7cVar.n;
        this.o = g7cVar.o;
        this.p = g7cVar.p;
        this.q = g7cVar.q;
        this.s = g7cVar.s;
        this.t = g7cVar.t;
        this.r = g7cVar.r;
        this.u = g7cVar.u;
        this.v = g7cVar.v;
        this.w = g7cVar.w;
        this.x = g7cVar.x;
        this.y = g7cVar.y;
        this.A = g7cVar.z;
        this.B = g7cVar.A;
        this.z = g7cVar.B;
        this.C = g7cVar.C;
        this.D = g7cVar.D;
        this.E = g7cVar.E;
        this.F = g7cVar.F;
        this.G = g7cVar.G;
        this.H = sr5.b(g7cVar.H);
        this.I = as5.q(g7cVar.I);
    }

    public static h7c b(Bundle bundle) {
        f7c f7cVar;
        g7c g7cVar = new g7c();
        h7c h7cVar = J;
        g7cVar.a = bundle.getInt(P, h7cVar.a);
        g7cVar.b = bundle.getInt(Q, h7cVar.b);
        g7cVar.c = bundle.getInt(R, h7cVar.c);
        g7cVar.d = bundle.getInt(S, h7cVar.d);
        g7cVar.e = bundle.getInt(T, h7cVar.e);
        g7cVar.f = bundle.getInt(U, h7cVar.f);
        g7cVar.g = bundle.getInt(V, h7cVar.g);
        g7cVar.h = bundle.getInt(W, h7cVar.h);
        g7cVar.i = bundle.getInt(X, h7cVar.i);
        int i = bundle.getInt(Y, h7cVar.j);
        g7cVar.j = i;
        g7cVar.k = g7cVar.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, h7cVar.k);
        g7cVar.l = bundle.getBoolean(Z, h7cVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        g7cVar.m = or5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        g7cVar.n = or5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        g7cVar.o = or5.r(stringArray3);
        g7cVar.p = bundle.getInt(i0, h7cVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        g7cVar.q = g7c.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        g7cVar.r = or5.r(stringArray5);
        g7cVar.s = bundle.getInt(L, h7cVar.s);
        g7cVar.t = bundle.getInt(b0, h7cVar.t);
        g7cVar.u = bundle.getInt(c0, h7cVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        g7cVar.v = or5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            i02 i02Var = new i02();
            String str = f7c.e;
            f7c f7cVar2 = f7c.d;
            i02Var.a = bundle2.getInt(str, f7cVar2.a);
            i02Var.b = bundle2.getBoolean(f7c.f, f7cVar2.b);
            i02Var.c = bundle2.getBoolean(f7c.g, f7cVar2.c);
            f7cVar = new f7c(i02Var);
        } else {
            i02 i02Var2 = new i02();
            f7c f7cVar3 = f7c.d;
            i02Var2.a = bundle.getInt(k0, f7cVar3.a);
            i02Var2.b = bundle.getBoolean(l0, f7cVar3.b);
            i02Var2.c = bundle.getBoolean(m0, f7cVar3.c);
            f7cVar = new f7c(i02Var2);
        }
        g7cVar.w = f7cVar;
        g7cVar.x = bundle.getBoolean(s0, h7cVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        g7cVar.y = g7c.e(stringArray7);
        g7cVar.z = bundle.getInt(N, h7cVar.A);
        g7cVar.A = g7cVar.y.isEmpty() && g7cVar.z == 0 && bundle.getBoolean(r0, h7cVar.B);
        g7cVar.C = bundle.getInt(j0, h7cVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        g7cVar.B = or5.r(stringArray8);
        g7cVar.D = bundle.getBoolean(O, h7cVar.D);
        g7cVar.E = bundle.getBoolean(o0, h7cVar.E);
        g7cVar.F = bundle.getBoolean(e0, h7cVar.F);
        g7cVar.G = bundle.getBoolean(f0, h7cVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        de9 b = parcelableArrayList == null ? de9.e : q31.b(new b41((byte) 19), parcelableArrayList);
        g7cVar.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            e7c e7cVar = (e7c) b.get(i2);
            g7cVar.H.put(e7cVar.a, e7cVar);
        }
        int[] intArray = bundle.getIntArray(h0);
        int[] iArr = new int[0];
        if (intArray == null) {
            intArray = iArr;
        }
        g7cVar.I = new HashSet();
        for (int i3 : intArray) {
            g7cVar.I.add(Integer.valueOf(i3));
        }
        return new h7c(g7cVar);
    }

    public g7c a() {
        g7c g7cVar = new g7c();
        g7cVar.d(this);
        return g7cVar;
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(P, this.a);
        bundle.putInt(Q, this.b);
        bundle.putInt(R, this.c);
        bundle.putInt(S, this.d);
        bundle.putInt(T, this.e);
        bundle.putInt(U, this.f);
        bundle.putInt(V, this.g);
        bundle.putInt(W, this.h);
        bundle.putInt(X, this.i);
        bundle.putInt(Y, this.j);
        bundle.putBoolean(q0, this.k);
        bundle.putBoolean(Z, this.l);
        bundle.putStringArray(a0, (String[]) this.m.toArray(new String[0]));
        bundle.putStringArray(p0, (String[]) this.o.toArray(new String[0]));
        bundle.putStringArray(t0, (String[]) this.n.toArray(new String[0]));
        bundle.putInt(i0, this.p);
        bundle.putStringArray(K, (String[]) this.q.toArray(new String[0]));
        bundle.putInt(L, this.s);
        bundle.putInt(b0, this.t);
        bundle.putInt(c0, this.u);
        bundle.putStringArray(u0, (String[]) this.r.toArray(new String[0]));
        bundle.putStringArray(d0, (String[]) this.v.toArray(new String[0]));
        bundle.putBoolean(s0, this.x);
        bundle.putStringArray(M, (String[]) this.y.toArray(new String[0]));
        bundle.putInt(N, this.A);
        bundle.putBoolean(r0, this.B);
        bundle.putStringArray(v0, (String[]) this.z.toArray(new String[0]));
        bundle.putInt(j0, this.C);
        bundle.putBoolean(O, this.D);
        f7c f7cVar = this.w;
        bundle.putInt(k0, f7cVar.a);
        boolean z = f7cVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = f7cVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f7c.e, f7cVar.a);
        bundle2.putBoolean(f7c.f, z);
        bundle2.putBoolean(f7c.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        ir5<e7c> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (e7c e7cVar : values) {
            e7cVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(e7c.c, e7cVar.a.c());
            bundle3.putIntArray(e7c.d, wve.e(e7cVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, wve.e(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        h7c h7cVar = (h7c) obj;
        return this.a == h7cVar.a && this.b == h7cVar.b && this.c == h7cVar.c && this.d == h7cVar.d && this.e == h7cVar.e && this.f == h7cVar.f && this.g == h7cVar.g && this.h == h7cVar.h && this.l == h7cVar.l && this.i == h7cVar.i && this.j == h7cVar.j && this.k == h7cVar.k && this.m.equals(h7cVar.m) && this.n.equals(h7cVar.n) && this.o.equals(h7cVar.o) && this.p == h7cVar.p && this.q.equals(h7cVar.q) && this.s == h7cVar.s && this.t == h7cVar.t && this.r.equals(h7cVar.r) && this.u == h7cVar.u && this.v.equals(h7cVar.v) && this.w.equals(h7cVar.w) && this.x == h7cVar.x && this.z.equals(h7cVar.z) && this.y.equals(h7cVar.y) && this.A == h7cVar.A && this.B == h7cVar.B && this.C == h7cVar.C && this.D == h7cVar.D && this.E == h7cVar.E && this.F == h7cVar.F && this.G == h7cVar.G && wye.b(this.H, h7cVar.H) && this.I.equals(h7cVar.I);
    }

    public int hashCode() {
        return this.I.hashCode() + ((this.H.hashCode() + ((((((((((((this.z.hashCode() + ((((((this.y.hashCode() + ((((this.w.hashCode() + ((this.v.hashCode() + ((((this.r.hashCode() + ((((((this.q.hashCode() + ((((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + (this.l ? 1 : 0)) * 31) + this.i) * 31) + this.j) * 31) + (this.k ? 1 : 0)) * 31)) * 31)) * 31)) * 31) + this.p) * 31)) * 31) + this.s) * 31) + this.t) * 31)) * 31) + this.u) * 31)) * 31)) * 31) + (this.x ? 1 : 0)) * 31)) * 31) + this.A) * 31) + (this.B ? 1 : 0)) * 31)) * 31) + this.C) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31)) * 31);
    }
}
