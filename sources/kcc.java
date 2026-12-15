// default package

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class kcc {
    public static final kcc J = new kcc(new jcc());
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
    public final dv5 H;
    public final lv5 I;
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
    public final ji9 m;
    public final ji9 n;
    public final ji9 o;
    public final int p;
    public final ji9 q;
    public final ji9 r;
    public final int s;
    public final int t;
    public final int u;
    public final ji9 v;
    public final icc w;
    public final boolean x;
    public final ji9 y;
    public final ji9 z;

    static {
        String str = pmc.a;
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

    public kcc(jcc jccVar) {
        this.a = jccVar.a;
        this.b = jccVar.b;
        this.c = jccVar.c;
        this.d = jccVar.d;
        this.e = jccVar.e;
        this.f = jccVar.f;
        this.g = jccVar.g;
        this.h = jccVar.h;
        this.i = jccVar.i;
        this.j = jccVar.j;
        this.k = jccVar.k;
        this.l = jccVar.l;
        this.m = jccVar.m;
        this.n = jccVar.n;
        this.o = jccVar.o;
        this.p = jccVar.p;
        this.q = jccVar.q;
        this.s = jccVar.s;
        this.t = jccVar.t;
        this.r = jccVar.r;
        this.u = jccVar.u;
        this.v = jccVar.v;
        this.w = jccVar.w;
        this.x = jccVar.x;
        this.y = jccVar.y;
        this.A = jccVar.z;
        this.B = jccVar.A;
        this.z = jccVar.B;
        this.C = jccVar.C;
        this.D = jccVar.D;
        this.E = jccVar.E;
        this.F = jccVar.F;
        this.G = jccVar.G;
        this.H = dv5.b(jccVar.H);
        this.I = lv5.q(jccVar.I);
    }

    public static kcc b(Bundle bundle) {
        icc iccVar;
        jcc jccVar = new jcc();
        kcc kccVar = J;
        jccVar.a = bundle.getInt(P, kccVar.a);
        jccVar.b = bundle.getInt(Q, kccVar.b);
        jccVar.c = bundle.getInt(R, kccVar.c);
        jccVar.d = bundle.getInt(S, kccVar.d);
        jccVar.e = bundle.getInt(T, kccVar.e);
        jccVar.f = bundle.getInt(U, kccVar.f);
        jccVar.g = bundle.getInt(V, kccVar.g);
        jccVar.h = bundle.getInt(W, kccVar.h);
        jccVar.i = bundle.getInt(X, kccVar.i);
        int i = bundle.getInt(Y, kccVar.j);
        jccVar.j = i;
        jccVar.k = jccVar.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, kccVar.k);
        jccVar.l = bundle.getBoolean(Z, kccVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        jccVar.m = zu5.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        jccVar.n = zu5.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        jccVar.o = zu5.r(stringArray3);
        jccVar.p = bundle.getInt(i0, kccVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        jccVar.q = jcc.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        jccVar.r = zu5.r(stringArray5);
        jccVar.s = bundle.getInt(L, kccVar.s);
        jccVar.t = bundle.getInt(b0, kccVar.t);
        jccVar.u = bundle.getInt(c0, kccVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        jccVar.v = zu5.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            b12 b12Var = new b12();
            String str = icc.e;
            icc iccVar2 = icc.d;
            b12Var.a = bundle2.getInt(str, iccVar2.a);
            b12Var.b = bundle2.getBoolean(icc.f, iccVar2.b);
            b12Var.c = bundle2.getBoolean(icc.g, iccVar2.c);
            iccVar = new icc(b12Var);
        } else {
            b12 b12Var2 = new b12();
            icc iccVar3 = icc.d;
            b12Var2.a = bundle.getInt(k0, iccVar3.a);
            b12Var2.b = bundle.getBoolean(l0, iccVar3.b);
            b12Var2.c = bundle.getBoolean(m0, iccVar3.c);
            iccVar = new icc(b12Var2);
        }
        jccVar.w = iccVar;
        jccVar.x = bundle.getBoolean(s0, kccVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        jccVar.y = jcc.e(stringArray7);
        jccVar.z = bundle.getInt(N, kccVar.A);
        jccVar.A = jccVar.y.isEmpty() && jccVar.z == 0 && bundle.getBoolean(r0, kccVar.B);
        jccVar.C = bundle.getInt(j0, kccVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        jccVar.B = zu5.r(stringArray8);
        jccVar.D = bundle.getBoolean(O, kccVar.D);
        jccVar.E = bundle.getBoolean(o0, kccVar.E);
        jccVar.F = bundle.getBoolean(e0, kccVar.F);
        jccVar.G = bundle.getBoolean(f0, kccVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        ji9 b = parcelableArrayList == null ? ji9.e : n41.b(new y41((byte) 19), parcelableArrayList);
        jccVar.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            hcc hccVar = (hcc) b.get(i2);
            jccVar.H.put(hccVar.a, hccVar);
        }
        int[] intArray = bundle.getIntArray(h0);
        int[] iArr = new int[0];
        if (intArray == null) {
            intArray = iArr;
        }
        jccVar.I = new HashSet();
        for (int i3 : intArray) {
            jccVar.I.add(Integer.valueOf(i3));
        }
        return new kcc(jccVar);
    }

    public jcc a() {
        jcc jccVar = new jcc();
        jccVar.d(this);
        return jccVar;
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
        icc iccVar = this.w;
        bundle.putInt(k0, iccVar.a);
        boolean z = iccVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = iccVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(icc.e, iccVar.a);
        bundle2.putBoolean(icc.f, z);
        bundle2.putBoolean(icc.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        tu5<hcc> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (hcc hccVar : values) {
            hccVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(hcc.c, hccVar.a.c());
            bundle3.putIntArray(hcc.d, h1f.e(hccVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, h1f.e(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        kcc kccVar = (kcc) obj;
        return this.a == kccVar.a && this.b == kccVar.b && this.c == kccVar.c && this.d == kccVar.d && this.e == kccVar.e && this.f == kccVar.f && this.g == kccVar.g && this.h == kccVar.h && this.l == kccVar.l && this.i == kccVar.i && this.j == kccVar.j && this.k == kccVar.k && this.m.equals(kccVar.m) && this.n.equals(kccVar.n) && this.o.equals(kccVar.o) && this.p == kccVar.p && this.q.equals(kccVar.q) && this.s == kccVar.s && this.t == kccVar.t && this.r.equals(kccVar.r) && this.u == kccVar.u && this.v.equals(kccVar.v) && this.w.equals(kccVar.w) && this.x == kccVar.x && this.z.equals(kccVar.z) && this.y.equals(kccVar.y) && this.A == kccVar.A && this.B == kccVar.B && this.C == kccVar.C && this.D == kccVar.D && this.E == kccVar.E && this.F == kccVar.F && this.G == kccVar.G && g4f.b(this.H, kccVar.H) && this.I.equals(kccVar.I);
    }

    public int hashCode() {
        return this.I.hashCode() + ((this.H.hashCode() + ((((((((((((this.z.hashCode() + ((((((this.y.hashCode() + ((((this.w.hashCode() + ((this.v.hashCode() + ((((this.r.hashCode() + ((((((this.q.hashCode() + ((((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + (this.l ? 1 : 0)) * 31) + this.i) * 31) + this.j) * 31) + (this.k ? 1 : 0)) * 31)) * 31)) * 31)) * 31) + this.p) * 31)) * 31) + this.s) * 31) + this.t) * 31)) * 31) + this.u) * 31)) * 31)) * 31) + (this.x ? 1 : 0)) * 31)) * 31) + this.A) * 31) + (this.B ? 1 : 0)) * 31)) * 31) + this.C) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31)) * 31);
    }
}
