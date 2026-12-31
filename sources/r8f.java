// default package

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class r8f {
    public static final r8f J = new r8f(new q8f());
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
    public final zr5 H;
    public final hs5 I;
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
    public final wd9 m;
    public final wd9 n;
    public final wd9 o;
    public final int p;
    public final wd9 q;
    public final wd9 r;
    public final int s;
    public final int t;
    public final int u;
    public final wd9 v;
    public final p8f w;
    public final boolean x;
    public final wd9 y;
    public final wd9 z;

    static {
        String str = pjf.a;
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

    public r8f(q8f q8fVar) {
        this.a = q8fVar.a;
        this.b = q8fVar.b;
        this.c = q8fVar.c;
        this.d = q8fVar.d;
        this.e = q8fVar.e;
        this.f = q8fVar.f;
        this.g = q8fVar.g;
        this.h = q8fVar.h;
        this.i = q8fVar.i;
        this.j = q8fVar.j;
        this.k = q8fVar.k;
        this.l = q8fVar.l;
        this.m = q8fVar.m;
        this.n = q8fVar.n;
        this.o = q8fVar.o;
        this.p = q8fVar.p;
        this.q = q8fVar.q;
        this.s = q8fVar.s;
        this.t = q8fVar.t;
        this.r = q8fVar.r;
        this.u = q8fVar.u;
        this.v = q8fVar.v;
        this.w = q8fVar.w;
        this.x = q8fVar.x;
        this.y = q8fVar.y;
        this.A = q8fVar.z;
        this.B = q8fVar.A;
        this.z = q8fVar.B;
        this.C = q8fVar.C;
        this.D = q8fVar.D;
        this.E = q8fVar.E;
        this.F = q8fVar.F;
        this.G = q8fVar.G;
        this.H = zr5.b(q8fVar.H);
        this.I = hs5.q(q8fVar.I);
    }

    public static r8f b(Bundle bundle) {
        p8f p8fVar;
        q8f q8fVar = new q8f();
        r8f r8fVar = J;
        q8fVar.a = bundle.getInt(P, r8fVar.a);
        q8fVar.b = bundle.getInt(Q, r8fVar.b);
        q8fVar.c = bundle.getInt(R, r8fVar.c);
        q8fVar.d = bundle.getInt(S, r8fVar.d);
        q8fVar.e = bundle.getInt(T, r8fVar.e);
        q8fVar.f = bundle.getInt(U, r8fVar.f);
        q8fVar.g = bundle.getInt(V, r8fVar.g);
        q8fVar.h = bundle.getInt(W, r8fVar.h);
        q8fVar.i = bundle.getInt(X, r8fVar.i);
        int i = bundle.getInt(Y, r8fVar.j);
        q8fVar.j = i;
        q8fVar.k = q8fVar.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, r8fVar.k);
        q8fVar.l = bundle.getBoolean(Z, r8fVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        q8fVar.m = vr5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        q8fVar.n = vr5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        q8fVar.o = vr5.r(stringArray3);
        q8fVar.p = bundle.getInt(i0, r8fVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        q8fVar.q = q8f.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        q8fVar.r = vr5.r(stringArray5);
        q8fVar.s = bundle.getInt(L, r8fVar.s);
        q8fVar.t = bundle.getInt(b0, r8fVar.t);
        q8fVar.u = bundle.getInt(c0, r8fVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        q8fVar.v = vr5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            vz1 vz1Var = new vz1();
            String str = p8f.e;
            p8f p8fVar2 = p8f.d;
            vz1Var.a = bundle2.getInt(str, p8fVar2.a);
            vz1Var.b = bundle2.getBoolean(p8f.f, p8fVar2.b);
            vz1Var.c = bundle2.getBoolean(p8f.g, p8fVar2.c);
            p8fVar = new p8f(vz1Var);
        } else {
            vz1 vz1Var2 = new vz1();
            p8f p8fVar3 = p8f.d;
            vz1Var2.a = bundle.getInt(k0, p8fVar3.a);
            vz1Var2.b = bundle.getBoolean(l0, p8fVar3.b);
            vz1Var2.c = bundle.getBoolean(m0, p8fVar3.c);
            p8fVar = new p8f(vz1Var2);
        }
        q8fVar.w = p8fVar;
        q8fVar.x = bundle.getBoolean(s0, r8fVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        q8fVar.y = q8f.e(stringArray7);
        q8fVar.z = bundle.getInt(N, r8fVar.A);
        q8fVar.A = q8fVar.y.isEmpty() && q8fVar.z == 0 && bundle.getBoolean(r0, r8fVar.B);
        q8fVar.C = bundle.getInt(j0, r8fVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        q8fVar.B = vr5.r(stringArray8);
        q8fVar.D = bundle.getBoolean(O, r8fVar.D);
        q8fVar.E = bundle.getBoolean(o0, r8fVar.E);
        q8fVar.F = bundle.getBoolean(e0, r8fVar.F);
        q8fVar.G = bundle.getBoolean(f0, r8fVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        wd9 b = parcelableArrayList == null ? wd9.e : k41.b(new v41((byte) 19), parcelableArrayList);
        q8fVar.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            o8f o8fVar = (o8f) b.get(i2);
            q8fVar.H.put(o8fVar.a, o8fVar);
        }
        int[] intArray = bundle.getIntArray(h0);
        int[] iArr = new int[0];
        if (intArray == null) {
            intArray = iArr;
        }
        q8fVar.I = new HashSet();
        for (int i3 : intArray) {
            q8fVar.I.add(Integer.valueOf(i3));
        }
        return new r8f(q8fVar);
    }

    public q8f a() {
        q8f q8fVar = new q8f();
        q8fVar.d(this);
        return q8fVar;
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
        p8f p8fVar = this.w;
        bundle.putInt(k0, p8fVar.a);
        boolean z = p8fVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = p8fVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(p8f.e, p8fVar.a);
        bundle2.putBoolean(p8f.f, z);
        bundle2.putBoolean(p8f.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        rr5<o8f> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (o8f o8fVar : values) {
            o8fVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(o8f.c, o8fVar.a.c());
            bundle3.putIntArray(o8f.d, h1i.f(o8fVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, h1i.f(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        r8f r8fVar = (r8f) obj;
        return this.a == r8fVar.a && this.b == r8fVar.b && this.c == r8fVar.c && this.d == r8fVar.d && this.e == r8fVar.e && this.f == r8fVar.f && this.g == r8fVar.g && this.h == r8fVar.h && this.l == r8fVar.l && this.i == r8fVar.i && this.j == r8fVar.j && this.k == r8fVar.k && this.m.equals(r8fVar.m) && this.n.equals(r8fVar.n) && this.o.equals(r8fVar.o) && this.p == r8fVar.p && this.q.equals(r8fVar.q) && this.s == r8fVar.s && this.t == r8fVar.t && this.r.equals(r8fVar.r) && this.u == r8fVar.u && this.v.equals(r8fVar.v) && this.w.equals(r8fVar.w) && this.x == r8fVar.x && this.z.equals(r8fVar.z) && this.y.equals(r8fVar.y) && this.A == r8fVar.A && this.B == r8fVar.B && this.C == r8fVar.C && this.D == r8fVar.D && this.E == r8fVar.E && this.F == r8fVar.F && this.G == r8fVar.G && h3i.b(this.H, r8fVar.H) && this.I.equals(r8fVar.I);
    }

    public int hashCode() {
        return this.I.hashCode() + ((this.H.hashCode() + ((((((((((((this.z.hashCode() + ((((((this.y.hashCode() + ((((this.w.hashCode() + ((this.v.hashCode() + ((((this.r.hashCode() + ((((((this.q.hashCode() + ((((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + (this.l ? 1 : 0)) * 31) + this.i) * 31) + this.j) * 31) + (this.k ? 1 : 0)) * 31)) * 31)) * 31)) * 31) + this.p) * 31)) * 31) + this.s) * 31) + this.t) * 31)) * 31) + this.u) * 31)) * 31)) * 31) + (this.x ? 1 : 0)) * 31)) * 31) + this.A) * 31) + (this.B ? 1 : 0)) * 31)) * 31) + this.C) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31)) * 31);
    }
}
