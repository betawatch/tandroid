// default package

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class qlc {
    public static final qlc J = new qlc(new plc());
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
    public final b16 H;
    public final j16 I;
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
    public final zp9 m;
    public final zp9 n;
    public final zp9 o;
    public final int p;
    public final zp9 q;
    public final zp9 r;
    public final int s;
    public final int t;
    public final int u;
    public final zp9 v;
    public final olc w;
    public final boolean x;
    public final zp9 y;
    public final zp9 z;

    static {
        String str = swc.a;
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

    public qlc(plc plcVar) {
        this.a = plcVar.a;
        this.b = plcVar.b;
        this.c = plcVar.c;
        this.d = plcVar.d;
        this.e = plcVar.e;
        this.f = plcVar.f;
        this.g = plcVar.g;
        this.h = plcVar.h;
        this.i = plcVar.i;
        this.j = plcVar.j;
        this.k = plcVar.k;
        this.l = plcVar.l;
        this.m = plcVar.m;
        this.n = plcVar.n;
        this.o = plcVar.o;
        this.p = plcVar.p;
        this.q = plcVar.q;
        this.s = plcVar.s;
        this.t = plcVar.t;
        this.r = plcVar.r;
        this.u = plcVar.u;
        this.v = plcVar.v;
        this.w = plcVar.w;
        this.x = plcVar.x;
        this.y = plcVar.y;
        this.A = plcVar.z;
        this.B = plcVar.A;
        this.z = plcVar.B;
        this.C = plcVar.C;
        this.D = plcVar.D;
        this.E = plcVar.E;
        this.F = plcVar.F;
        this.G = plcVar.G;
        this.H = b16.b(plcVar.H);
        this.I = j16.q(plcVar.I);
    }

    public static qlc b(Bundle bundle) {
        olc olcVar;
        plc plcVar = new plc();
        qlc qlcVar = J;
        plcVar.a = bundle.getInt(P, qlcVar.a);
        plcVar.b = bundle.getInt(Q, qlcVar.b);
        plcVar.c = bundle.getInt(R, qlcVar.c);
        plcVar.d = bundle.getInt(S, qlcVar.d);
        plcVar.e = bundle.getInt(T, qlcVar.e);
        plcVar.f = bundle.getInt(U, qlcVar.f);
        plcVar.g = bundle.getInt(V, qlcVar.g);
        plcVar.h = bundle.getInt(W, qlcVar.h);
        plcVar.i = bundle.getInt(X, qlcVar.i);
        int i = bundle.getInt(Y, qlcVar.j);
        plcVar.j = i;
        plcVar.k = plcVar.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, qlcVar.k);
        plcVar.l = bundle.getBoolean(Z, qlcVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        plcVar.m = x06.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        plcVar.n = x06.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        plcVar.o = x06.r(stringArray3);
        plcVar.p = bundle.getInt(i0, qlcVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        plcVar.q = plc.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        plcVar.r = x06.r(stringArray5);
        plcVar.s = bundle.getInt(L, qlcVar.s);
        plcVar.t = bundle.getInt(b0, qlcVar.t);
        plcVar.u = bundle.getInt(c0, qlcVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        plcVar.v = x06.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            y22 y22Var = new y22();
            String str = olc.e;
            olc olcVar2 = olc.d;
            y22Var.a = bundle2.getInt(str, olcVar2.a);
            y22Var.b = bundle2.getBoolean(olc.f, olcVar2.b);
            y22Var.c = bundle2.getBoolean(olc.g, olcVar2.c);
            olcVar = new olc(y22Var);
        } else {
            y22 y22Var2 = new y22();
            olc olcVar3 = olc.d;
            y22Var2.a = bundle.getInt(k0, olcVar3.a);
            y22Var2.b = bundle.getBoolean(l0, olcVar3.b);
            y22Var2.c = bundle.getBoolean(m0, olcVar3.c);
            olcVar = new olc(y22Var2);
        }
        plcVar.w = olcVar;
        plcVar.x = bundle.getBoolean(s0, qlcVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        plcVar.y = plc.e(stringArray7);
        plcVar.z = bundle.getInt(N, qlcVar.A);
        plcVar.A = plcVar.y.isEmpty() && plcVar.z == 0 && bundle.getBoolean(r0, qlcVar.B);
        plcVar.C = bundle.getInt(j0, qlcVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        plcVar.B = x06.r(stringArray8);
        plcVar.D = bundle.getBoolean(O, qlcVar.D);
        plcVar.E = bundle.getBoolean(o0, qlcVar.E);
        plcVar.F = bundle.getBoolean(e0, qlcVar.F);
        plcVar.G = bundle.getBoolean(f0, qlcVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        zp9 b = parcelableArrayList == null ? zp9.e : c61.b(new n61((byte) 19), parcelableArrayList);
        plcVar.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            nlc nlcVar = (nlc) b.get(i2);
            plcVar.H.put(nlcVar.a, nlcVar);
        }
        int[] intArray = bundle.getIntArray(h0);
        int[] iArr = new int[0];
        if (intArray == null) {
            intArray = iArr;
        }
        plcVar.I = new HashSet();
        for (int i3 : intArray) {
            plcVar.I.add(Integer.valueOf(i3));
        }
        return new qlc(plcVar);
    }

    public plc a() {
        plc plcVar = new plc();
        plcVar.d(this);
        return plcVar;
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
        olc olcVar = this.w;
        bundle.putInt(k0, olcVar.a);
        boolean z = olcVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = olcVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(olc.e, olcVar.a);
        bundle2.putBoolean(olc.f, z);
        bundle2.putBoolean(olc.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        s06<nlc> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (nlc nlcVar : values) {
            nlcVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(nlc.c, nlcVar.a.c());
            bundle3.putIntArray(nlc.d, hdf.f(nlcVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, hdf.f(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        qlc qlcVar = (qlc) obj;
        return this.a == qlcVar.a && this.b == qlcVar.b && this.c == qlcVar.c && this.d == qlcVar.d && this.e == qlcVar.e && this.f == qlcVar.f && this.g == qlcVar.g && this.h == qlcVar.h && this.l == qlcVar.l && this.i == qlcVar.i && this.j == qlcVar.j && this.k == qlcVar.k && this.m.equals(qlcVar.m) && this.n.equals(qlcVar.n) && this.o.equals(qlcVar.o) && this.p == qlcVar.p && this.q.equals(qlcVar.q) && this.s == qlcVar.s && this.t == qlcVar.t && this.r.equals(qlcVar.r) && this.u == qlcVar.u && this.v.equals(qlcVar.v) && this.w.equals(qlcVar.w) && this.x == qlcVar.x && this.z.equals(qlcVar.z) && this.y.equals(qlcVar.y) && this.A == qlcVar.A && this.B == qlcVar.B && this.C == qlcVar.C && this.D == qlcVar.D && this.E == qlcVar.E && this.F == qlcVar.F && this.G == qlcVar.G && cgf.b(this.H, qlcVar.H) && this.I.equals(qlcVar.I);
    }

    public int hashCode() {
        return this.I.hashCode() + ((this.H.hashCode() + ((((((((((((this.z.hashCode() + ((((((this.y.hashCode() + ((((this.w.hashCode() + ((this.v.hashCode() + ((((this.r.hashCode() + ((((((this.q.hashCode() + ((((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + (this.l ? 1 : 0)) * 31) + this.i) * 31) + this.j) * 31) + (this.k ? 1 : 0)) * 31)) * 31)) * 31)) * 31) + this.p) * 31)) * 31) + this.s) * 31) + this.t) * 31)) * 31) + this.u) * 31)) * 31)) * 31) + (this.x ? 1 : 0)) * 31)) * 31) + this.A) * 31) + (this.B ? 1 : 0)) * 31)) * 31) + this.C) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31)) * 31);
    }
}
