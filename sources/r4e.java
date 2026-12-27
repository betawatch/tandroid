// default package

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class r4e {
    public static final r4e J = new r4e(new q4e());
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
    public final v06 H;
    public final d16 I;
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
    public final up9 m;
    public final up9 n;
    public final up9 o;
    public final int p;
    public final up9 q;
    public final up9 r;
    public final int s;
    public final int t;
    public final int u;
    public final up9 v;
    public final p4e w;
    public final boolean x;
    public final up9 y;
    public final up9 z;

    static {
        String str = ufe.a;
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

    public r4e(q4e q4eVar) {
        this.a = q4eVar.a;
        this.b = q4eVar.b;
        this.c = q4eVar.c;
        this.d = q4eVar.d;
        this.e = q4eVar.e;
        this.f = q4eVar.f;
        this.g = q4eVar.g;
        this.h = q4eVar.h;
        this.i = q4eVar.i;
        this.j = q4eVar.j;
        this.k = q4eVar.k;
        this.l = q4eVar.l;
        this.m = q4eVar.m;
        this.n = q4eVar.n;
        this.o = q4eVar.o;
        this.p = q4eVar.p;
        this.q = q4eVar.q;
        this.s = q4eVar.s;
        this.t = q4eVar.t;
        this.r = q4eVar.r;
        this.u = q4eVar.u;
        this.v = q4eVar.v;
        this.w = q4eVar.w;
        this.x = q4eVar.x;
        this.y = q4eVar.y;
        this.A = q4eVar.z;
        this.B = q4eVar.A;
        this.z = q4eVar.B;
        this.C = q4eVar.C;
        this.D = q4eVar.D;
        this.E = q4eVar.E;
        this.F = q4eVar.F;
        this.G = q4eVar.G;
        this.H = v06.b(q4eVar.H);
        this.I = d16.q(q4eVar.I);
    }

    public static r4e b(Bundle bundle) {
        p4e p4eVar;
        q4e q4eVar = new q4e();
        r4e r4eVar = J;
        q4eVar.a = bundle.getInt(P, r4eVar.a);
        q4eVar.b = bundle.getInt(Q, r4eVar.b);
        q4eVar.c = bundle.getInt(R, r4eVar.c);
        q4eVar.d = bundle.getInt(S, r4eVar.d);
        q4eVar.e = bundle.getInt(T, r4eVar.e);
        q4eVar.f = bundle.getInt(U, r4eVar.f);
        q4eVar.g = bundle.getInt(V, r4eVar.g);
        q4eVar.h = bundle.getInt(W, r4eVar.h);
        q4eVar.i = bundle.getInt(X, r4eVar.i);
        int i = bundle.getInt(Y, r4eVar.j);
        q4eVar.j = i;
        q4eVar.k = q4eVar.i == Integer.MAX_VALUE && i == Integer.MAX_VALUE && bundle.getBoolean(q0, r4eVar.k);
        q4eVar.l = bundle.getBoolean(Z, r4eVar.l);
        String[] stringArray = bundle.getStringArray(a0);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        q4eVar.m = r06.r(stringArray);
        String[] stringArray2 = bundle.getStringArray(t0);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        q4eVar.n = r06.r(stringArray2);
        String[] stringArray3 = bundle.getStringArray(p0);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        q4eVar.o = r06.r(stringArray3);
        q4eVar.p = bundle.getInt(i0, r4eVar.p);
        String[] stringArray4 = bundle.getStringArray(K);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        q4eVar.q = q4e.e(stringArray4);
        String[] stringArray5 = bundle.getStringArray(u0);
        String[] strArr5 = new String[0];
        if (stringArray5 == null) {
            stringArray5 = strArr5;
        }
        q4eVar.r = r06.r(stringArray5);
        q4eVar.s = bundle.getInt(L, r4eVar.s);
        q4eVar.t = bundle.getInt(b0, r4eVar.t);
        q4eVar.u = bundle.getInt(c0, r4eVar.u);
        String[] stringArray6 = bundle.getStringArray(d0);
        String[] strArr6 = new String[0];
        if (stringArray6 == null) {
            stringArray6 = strArr6;
        }
        q4eVar.v = r06.r(stringArray6);
        Bundle bundle2 = bundle.getBundle(n0);
        if (bundle2 != null) {
            s22 s22Var = new s22();
            String str = p4e.e;
            p4e p4eVar2 = p4e.d;
            s22Var.a = bundle2.getInt(str, p4eVar2.a);
            s22Var.b = bundle2.getBoolean(p4e.f, p4eVar2.b);
            s22Var.c = bundle2.getBoolean(p4e.g, p4eVar2.c);
            p4eVar = new p4e(s22Var);
        } else {
            s22 s22Var2 = new s22();
            p4e p4eVar3 = p4e.d;
            s22Var2.a = bundle.getInt(k0, p4eVar3.a);
            s22Var2.b = bundle.getBoolean(l0, p4eVar3.b);
            s22Var2.c = bundle.getBoolean(m0, p4eVar3.c);
            p4eVar = new p4e(s22Var2);
        }
        q4eVar.w = p4eVar;
        q4eVar.x = bundle.getBoolean(s0, r4eVar.x);
        String[] stringArray7 = bundle.getStringArray(M);
        String[] strArr7 = new String[0];
        if (stringArray7 == null) {
            stringArray7 = strArr7;
        }
        q4eVar.y = q4e.e(stringArray7);
        q4eVar.z = bundle.getInt(N, r4eVar.A);
        q4eVar.A = q4eVar.y.isEmpty() && q4eVar.z == 0 && bundle.getBoolean(r0, r4eVar.B);
        q4eVar.C = bundle.getInt(j0, r4eVar.C);
        String[] stringArray8 = bundle.getStringArray(v0);
        String[] strArr8 = new String[0];
        if (stringArray8 == null) {
            stringArray8 = strArr8;
        }
        q4eVar.B = r06.r(stringArray8);
        q4eVar.D = bundle.getBoolean(O, r4eVar.D);
        q4eVar.E = bundle.getBoolean(o0, r4eVar.E);
        q4eVar.F = bundle.getBoolean(e0, r4eVar.F);
        q4eVar.G = bundle.getBoolean(f0, r4eVar.G);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(g0);
        up9 b = parcelableArrayList == null ? up9.e : x51.b(new i61((byte) 19), parcelableArrayList);
        q4eVar.H = new HashMap();
        for (int i2 = 0; i2 < b.d; i2++) {
            o4e o4eVar = (o4e) b.get(i2);
            q4eVar.H.put(o4eVar.a, o4eVar);
        }
        int[] intArray = bundle.getIntArray(h0);
        int[] iArr = new int[0];
        if (intArray == null) {
            intArray = iArr;
        }
        q4eVar.I = new HashSet();
        for (int i3 : intArray) {
            q4eVar.I.add(Integer.valueOf(i3));
        }
        return new r4e(q4eVar);
    }

    public q4e a() {
        q4e q4eVar = new q4e();
        q4eVar.d(this);
        return q4eVar;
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
        p4e p4eVar = this.w;
        bundle.putInt(k0, p4eVar.a);
        boolean z = p4eVar.b;
        bundle.putBoolean(l0, z);
        boolean z2 = p4eVar.c;
        bundle.putBoolean(m0, z2);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(p4e.e, p4eVar.a);
        bundle2.putBoolean(p4e.f, z);
        bundle2.putBoolean(p4e.g, z2);
        bundle.putBundle(n0, bundle2);
        bundle.putBoolean(o0, this.E);
        bundle.putBoolean(e0, this.F);
        bundle.putBoolean(f0, this.G);
        m06<o4e> values = this.H.values();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(values.size());
        for (o4e o4eVar : values) {
            o4eVar.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(o4e.c, o4eVar.a.c());
            bundle3.putIntArray(o4e.d, lwg.f(o4eVar.b));
            arrayList.add(bundle3);
        }
        bundle.putParcelableArrayList(g0, arrayList);
        bundle.putIntArray(h0, lwg.f(this.I));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        r4e r4eVar = (r4e) obj;
        return this.a == r4eVar.a && this.b == r4eVar.b && this.c == r4eVar.c && this.d == r4eVar.d && this.e == r4eVar.e && this.f == r4eVar.f && this.g == r4eVar.g && this.h == r4eVar.h && this.l == r4eVar.l && this.i == r4eVar.i && this.j == r4eVar.j && this.k == r4eVar.k && this.m.equals(r4eVar.m) && this.n.equals(r4eVar.n) && this.o.equals(r4eVar.o) && this.p == r4eVar.p && this.q.equals(r4eVar.q) && this.s == r4eVar.s && this.t == r4eVar.t && this.r.equals(r4eVar.r) && this.u == r4eVar.u && this.v.equals(r4eVar.v) && this.w.equals(r4eVar.w) && this.x == r4eVar.x && this.z.equals(r4eVar.z) && this.y.equals(r4eVar.y) && this.A == r4eVar.A && this.B == r4eVar.B && this.C == r4eVar.C && this.D == r4eVar.D && this.E == r4eVar.E && this.F == r4eVar.F && this.G == r4eVar.G && dzg.b(this.H, r4eVar.H) && this.I.equals(r4eVar.I);
    }

    public int hashCode() {
        return this.I.hashCode() + ((this.H.hashCode() + ((((((((((((this.z.hashCode() + ((((((this.y.hashCode() + ((((this.w.hashCode() + ((this.v.hashCode() + ((((this.r.hashCode() + ((((((this.q.hashCode() + ((((this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + (this.l ? 1 : 0)) * 31) + this.i) * 31) + this.j) * 31) + (this.k ? 1 : 0)) * 31)) * 31)) * 31)) * 31) + this.p) * 31)) * 31) + this.s) * 31) + this.t) * 31)) * 31) + this.u) * 31)) * 31)) * 31) + (this.x ? 1 : 0)) * 31)) * 31) + this.A) * 31) + (this.B ? 1 : 0)) * 31)) * 31) + this.C) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31)) * 31);
    }
}
