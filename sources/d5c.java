// default package

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class d5c {
    public static final d5c J = new d5c(new c5c());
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
    public final oq5 H;
    public final wq5 I;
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
    public final bc9 m;
    public final bc9 n;
    public final bc9 o;
    public final int p;
    public final bc9 q;
    public final bc9 r;
    public final int s;
    public final int t;
    public final int u;
    public final bc9 v;
    public final b5c w;
    public final boolean x;
    public final bc9 y;
    public final bc9 z;

    static {
        String str = ifc.a;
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

    public d5c(c5c c5cVar) {
        this.a = c5cVar.a;
        this.b = c5cVar.b;
        this.c = c5cVar.c;
        this.d = c5cVar.d;
        this.e = c5cVar.e;
        this.f = c5cVar.f;
        this.g = c5cVar.g;
        this.h = c5cVar.h;
        this.i = c5cVar.i;
        this.j = c5cVar.j;
        this.k = c5cVar.k;
        this.l = c5cVar.l;
        this.m = c5cVar.m;
        this.n = c5cVar.n;
        this.o = c5cVar.o;
        this.p = c5cVar.p;
        this.q = c5cVar.q;
        this.s = c5cVar.s;
        this.t = c5cVar.t;
        this.r = c5cVar.r;
        this.u = c5cVar.u;
        this.v = c5cVar.v;
        this.w = c5cVar.w;
        this.x = c5cVar.x;
        this.y = c5cVar.y;
        this.A = c5cVar.z;
        this.B = c5cVar.A;
        this.z = c5cVar.B;
        this.C = c5cVar.C;
        this.D = c5cVar.D;
        this.E = c5cVar.E;
        this.F = c5cVar.F;
        this.G = c5cVar.G;
        this.H = oq5.b(c5cVar.H);
        this.I = wq5.q(c5cVar.I);
    }

    public static d5c b(Bundle bundle) {
        b5c b5cVar;
        c5c c5cVar = new c5c();
        d5c d5cVar = J;
        c5cVar.a = bundle.getInt(P, d5cVar.a);
        c5cVar.b = bundle.getInt(Q, d5cVar.b);
        c5cVar.c = bundle.getInt(R, d5cVar.c);
        c5cVar.d = bundle.getInt(S, d5cVar.d);
        c5cVar.e = bundle.getInt(T, d5cVar.e);
        c5cVar.f = bundle.getInt(U, d5cVar.f);
        c5cVar.g = bundle.getInt(V, d5cVar.g);
        c5cVar.h = bundle.getInt(W, d5cVar.h);
        c5cVar.i = bundle.getInt(X, d5cVar.i);
        int i = bundle.getInt(Y, d5cVar.j);
        c5cVar.j = i;
        c5cVar.k = c5cVar.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, d5cVar.k);
        c5cVar.l = bundle.getBoolean(Z, d5cVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        c5cVar.m = kq5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        c5cVar.n = kq5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        c5cVar.o = kq5.r(stringArray3);
        c5cVar.p = bundle.getInt(i0, d5cVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        c5cVar.q = c5c.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        c5cVar.r = kq5.r(stringArray5);
        c5cVar.s = bundle.getInt(L, d5cVar.s);
        c5cVar.t = bundle.getInt(b0, d5cVar.t);
        c5cVar.u = bundle.getInt(c0, d5cVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        c5cVar.v = kq5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            t02 t02Var = new t02();
            String str = b5c.e;
            b5c b5cVar2 = b5c.d;
            t02Var.a = bundle2.getInt(str, b5cVar2.a);
            t02Var.b = bundle2.getBoolean(b5c.f, b5cVar2.b);
            t02Var.c = bundle2.getBoolean(b5c.g, b5cVar2.c);
            b5cVar = new b5c(t02Var);
        } else {
            t02 t02Var2 = new t02();
            b5c b5cVar3 = b5c.d;
            t02Var2.a = bundle.getInt(k0, b5cVar3.a);
            t02Var2.b = bundle.getBoolean(l0, b5cVar3.b);
            t02Var2.c = bundle.getBoolean(m0, b5cVar3.c);
            b5cVar = new b5c(t02Var2);
        }
        c5cVar.w = b5cVar;
        c5cVar.x = bundle.getBoolean(s0, d5cVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        c5cVar.y = c5c.e(stringArray7);
        c5cVar.z = bundle.getInt(N, d5cVar.A);
        c5cVar.A = c5cVar.y.isEmpty() && c5cVar.z == 0 && bundle.getBoolean(r0, d5cVar.B);
        c5cVar.C = bundle.getInt(j0, d5cVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        c5cVar.B = kq5.r(stringArray8);
        c5cVar.D = bundle.getBoolean(O, d5cVar.D);
        c5cVar.E = bundle.getBoolean(o0, d5cVar.E);
        c5cVar.F = bundle.getBoolean(e0, d5cVar.F);
        c5cVar.G = bundle.getBoolean(f0, d5cVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        bc9 b = parcelableArrayList == null ? bc9.e : e41.b(new p41((byte) 19), parcelableArrayList);
        c5cVar.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            a5c a5cVar = (a5c) b.get(i2);
            c5cVar.H.put(a5cVar.a, a5cVar);
        }
        int[] intArray = bundle.getIntArray(h0);
        int[] iArr = new int[0];
        if (intArray == null) {
            intArray = iArr;
        }
        c5cVar.I = new HashSet();
        for (int i3 : intArray) {
            c5cVar.I.add(Integer.valueOf(i3));
        }
        return new d5c(c5cVar);
    }

    public c5c a() {
        c5c c5cVar = new c5c();
        c5cVar.d(this);
        return c5cVar;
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
        b5c b5cVar = this.w;
        bundle.putInt(k0, b5cVar.a);
        boolean z = b5cVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = b5cVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(b5c.e, b5cVar.a);
        bundle2.putBoolean(b5c.f, z);
        bundle2.putBoolean(b5c.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        eq5<a5c> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (a5c a5cVar : values) {
            a5cVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(a5c.c, a5cVar.a.c());
            bundle3.putIntArray(a5c.d, ite.e(a5cVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, ite.e(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d5c d5cVar = (d5c) obj;
        return this.a == d5cVar.a && this.b == d5cVar.b && this.c == d5cVar.c && this.d == d5cVar.d && this.e == d5cVar.e && this.f == d5cVar.f && this.g == d5cVar.g && this.h == d5cVar.h && this.l == d5cVar.l && this.i == d5cVar.i && this.j == d5cVar.j && this.k == d5cVar.k && this.m.equals(d5cVar.m) && this.n.equals(d5cVar.n) && this.o.equals(d5cVar.o) && this.p == d5cVar.p && this.q.equals(d5cVar.q) && this.s == d5cVar.s && this.t == d5cVar.t && this.r.equals(d5cVar.r) && this.u == d5cVar.u && this.v.equals(d5cVar.v) && this.w.equals(d5cVar.w) && this.x == d5cVar.x && this.z.equals(d5cVar.z) && this.y.equals(d5cVar.y) && this.A == d5cVar.A && this.B == d5cVar.B && this.C == d5cVar.C && this.D == d5cVar.D && this.E == d5cVar.E && this.F == d5cVar.F && this.G == d5cVar.G && iwe.b(this.H, d5cVar.H) && this.I.equals(d5cVar.I);
    }

    public int hashCode() {
        return this.I.hashCode() + ((this.H.hashCode() + ((((((((((((this.z.hashCode() + ((((((this.y.hashCode() + ((((this.w.hashCode() + ((this.v.hashCode() + ((((this.r.hashCode() + ((((((this.q.hashCode() + ((((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + (this.l ? 1 : 0)) * 31) + this.i) * 31) + this.j) * 31) + (this.k ? 1 : 0)) * 31)) * 31)) * 31)) * 31) + this.p) * 31)) * 31) + this.s) * 31) + this.t) * 31)) * 31) + this.u) * 31)) * 31)) * 31) + (this.x ? 1 : 0)) * 31)) * 31) + this.A) * 31) + (this.B ? 1 : 0)) * 31)) * 31) + this.C) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31)) * 31);
    }
}
