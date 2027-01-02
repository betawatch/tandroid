// default package

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class u8f {
    public static final u8f J = new u8f(new t8f());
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
    public final bq5 H;
    public final jq5 I;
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
    public final da9 m;
    public final da9 n;
    public final da9 o;
    public final int p;
    public final da9 q;
    public final da9 r;
    public final int s;
    public final int t;
    public final int u;
    public final da9 v;
    public final s8f w;
    public final boolean x;
    public final da9 y;
    public final da9 z;

    static {
        String str = ojf.a;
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

    public u8f(t8f t8fVar) {
        this.a = t8fVar.a;
        this.b = t8fVar.b;
        this.c = t8fVar.c;
        this.d = t8fVar.d;
        this.e = t8fVar.e;
        this.f = t8fVar.f;
        this.g = t8fVar.g;
        this.h = t8fVar.h;
        this.i = t8fVar.i;
        this.j = t8fVar.j;
        this.k = t8fVar.k;
        this.l = t8fVar.l;
        this.m = t8fVar.m;
        this.n = t8fVar.n;
        this.o = t8fVar.o;
        this.p = t8fVar.p;
        this.q = t8fVar.q;
        this.s = t8fVar.s;
        this.t = t8fVar.t;
        this.r = t8fVar.r;
        this.u = t8fVar.u;
        this.v = t8fVar.v;
        this.w = t8fVar.w;
        this.x = t8fVar.x;
        this.y = t8fVar.y;
        this.A = t8fVar.z;
        this.B = t8fVar.A;
        this.z = t8fVar.B;
        this.C = t8fVar.C;
        this.D = t8fVar.D;
        this.E = t8fVar.E;
        this.F = t8fVar.F;
        this.G = t8fVar.G;
        this.H = bq5.b(t8fVar.H);
        this.I = jq5.q(t8fVar.I);
    }

    public static u8f b(Bundle bundle) {
        s8f s8fVar;
        t8f t8fVar = new t8f();
        u8f u8fVar = J;
        t8fVar.a = bundle.getInt(P, u8fVar.a);
        t8fVar.b = bundle.getInt(Q, u8fVar.b);
        t8fVar.c = bundle.getInt(R, u8fVar.c);
        t8fVar.d = bundle.getInt(S, u8fVar.d);
        t8fVar.e = bundle.getInt(T, u8fVar.e);
        t8fVar.f = bundle.getInt(U, u8fVar.f);
        t8fVar.g = bundle.getInt(V, u8fVar.g);
        t8fVar.h = bundle.getInt(W, u8fVar.h);
        t8fVar.i = bundle.getInt(X, u8fVar.i);
        int i = bundle.getInt(Y, u8fVar.j);
        t8fVar.j = i;
        t8fVar.k = t8fVar.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, u8fVar.k);
        t8fVar.l = bundle.getBoolean(Z, u8fVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        t8fVar.m = xp5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        t8fVar.n = xp5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        t8fVar.o = xp5.r(stringArray3);
        t8fVar.p = bundle.getInt(i0, u8fVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        t8fVar.q = t8f.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        t8fVar.r = xp5.r(stringArray5);
        t8fVar.s = bundle.getInt(L, u8fVar.s);
        t8fVar.t = bundle.getInt(b0, u8fVar.t);
        t8fVar.u = bundle.getInt(c0, u8fVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        t8fVar.v = xp5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            iz1 iz1Var = new iz1();
            String str = s8f.e;
            s8f s8fVar2 = s8f.d;
            iz1Var.a = bundle2.getInt(str, s8fVar2.a);
            iz1Var.b = bundle2.getBoolean(s8f.f, s8fVar2.b);
            iz1Var.c = bundle2.getBoolean(s8f.g, s8fVar2.c);
            s8fVar = new s8f(iz1Var);
        } else {
            iz1 iz1Var2 = new iz1();
            s8f s8fVar3 = s8f.d;
            iz1Var2.a = bundle.getInt(k0, s8fVar3.a);
            iz1Var2.b = bundle.getBoolean(l0, s8fVar3.b);
            iz1Var2.c = bundle.getBoolean(m0, s8fVar3.c);
            s8fVar = new s8f(iz1Var2);
        }
        t8fVar.w = s8fVar;
        t8fVar.x = bundle.getBoolean(s0, u8fVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        t8fVar.y = t8f.e(stringArray7);
        t8fVar.z = bundle.getInt(N, u8fVar.A);
        t8fVar.A = t8fVar.y.isEmpty() && t8fVar.z == 0 && bundle.getBoolean(r0, u8fVar.B);
        t8fVar.C = bundle.getInt(j0, u8fVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        t8fVar.B = xp5.r(stringArray8);
        t8fVar.D = bundle.getBoolean(O, u8fVar.D);
        t8fVar.E = bundle.getBoolean(o0, u8fVar.E);
        t8fVar.F = bundle.getBoolean(e0, u8fVar.F);
        t8fVar.G = bundle.getBoolean(f0, u8fVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        da9 b = parcelableArrayList == null ? da9.e : e41.b(new p41((byte) 19), parcelableArrayList);
        t8fVar.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            r8f r8fVar = (r8f) b.get(i2);
            t8fVar.H.put(r8fVar.a, r8fVar);
        }
        int[] intArray = bundle.getIntArray(h0);
        int[] iArr = new int[0];
        if (intArray == null) {
            intArray = iArr;
        }
        t8fVar.I = new HashSet();
        for (int i3 : intArray) {
            t8fVar.I.add(Integer.valueOf(i3));
        }
        return new u8f(t8fVar);
    }

    public t8f a() {
        t8f t8fVar = new t8f();
        t8fVar.d(this);
        return t8fVar;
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
        s8f s8fVar = this.w;
        bundle.putInt(k0, s8fVar.a);
        boolean z = s8fVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = s8fVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(s8f.e, s8fVar.a);
        bundle2.putBoolean(s8f.f, z);
        bundle2.putBoolean(s8f.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        tp5<r8f> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (r8f r8fVar : values) {
            r8fVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(r8f.c, r8fVar.a.c());
            bundle3.putIntArray(r8f.d, k1i.f(r8fVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, k1i.f(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        u8f u8fVar = (u8f) obj;
        return this.a == u8fVar.a && this.b == u8fVar.b && this.c == u8fVar.c && this.d == u8fVar.d && this.e == u8fVar.e && this.f == u8fVar.f && this.g == u8fVar.g && this.h == u8fVar.h && this.l == u8fVar.l && this.i == u8fVar.i && this.j == u8fVar.j && this.k == u8fVar.k && this.m.equals(u8fVar.m) && this.n.equals(u8fVar.n) && this.o.equals(u8fVar.o) && this.p == u8fVar.p && this.q.equals(u8fVar.q) && this.s == u8fVar.s && this.t == u8fVar.t && this.r.equals(u8fVar.r) && this.u == u8fVar.u && this.v.equals(u8fVar.v) && this.w.equals(u8fVar.w) && this.x == u8fVar.x && this.z.equals(u8fVar.z) && this.y.equals(u8fVar.y) && this.A == u8fVar.A && this.B == u8fVar.B && this.C == u8fVar.C && this.D == u8fVar.D && this.E == u8fVar.E && this.F == u8fVar.F && this.G == u8fVar.G && i3i.b(this.H, u8fVar.H) && this.I.equals(u8fVar.I);
    }

    public int hashCode() {
        return this.I.hashCode() + ((this.H.hashCode() + ((((((((((((this.z.hashCode() + ((((((this.y.hashCode() + ((((this.w.hashCode() + ((this.v.hashCode() + ((((this.r.hashCode() + ((((((this.q.hashCode() + ((((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + (this.l ? 1 : 0)) * 31) + this.i) * 31) + this.j) * 31) + (this.k ? 1 : 0)) * 31)) * 31)) * 31)) * 31) + this.p) * 31)) * 31) + this.s) * 31) + this.t) * 31)) * 31) + this.u) * 31)) * 31)) * 31) + (this.x ? 1 : 0)) * 31)) * 31) + this.A) * 31) + (this.B ? 1 : 0)) * 31)) * 31) + this.C) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31)) * 31);
    }
}
