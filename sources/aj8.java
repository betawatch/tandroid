// default package

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class aj8 {
    public static final aj8 H;
    public static final String I;
    public static final String J;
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
    public final int A;
    public final xu6 B;
    public final long C;
    public final long D;
    public final long E;
    public final w8f F;
    public final u8f G;
    public final v54 a;
    public final int b;
    public final i9a c;
    public final si8 d;
    public final si8 e;
    public final int f;
    public final di8 g;
    public final int h;
    public final boolean i;
    public final dze j;
    public final int k;
    public final bpf l;
    public final xu6 m;
    public final float n;
    public final float o;
    public final int p;
    public final h10 q;
    public final t33 r;
    public final of3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        i9a i9aVar = i9a.l;
        si8 si8Var = i9a.k;
        di8 di8Var = di8.d;
        bpf bpfVar = bpf.d;
        zye zyeVar = dze.a;
        xu6 xu6Var = xu6.M;
        H = new aj8(null, 0, i9aVar, si8Var, si8Var, 0, di8Var, 0, false, bpfVar, zyeVar, 0, xu6Var, 1.0f, 1.0f, h10.i, 0, t33.d, of3.c, 0, false, false, 1, 0, 1, false, false, xu6Var, 5000L, 15000L, 3000L, w8f.b, u8f.J);
        String str = ojf.a;
        I = "1";
        J = "2";
        K = "3";
        L = "4";
        M = "5";
        N = "6";
        O = "7";
        P = "x";
        Q = "8";
        R = "9";
        S = "a";
        T = "b";
        U = "c";
        V = "d";
        W = "e";
        X = "f";
        Y = "g";
        Z = "h";
        a0 = "i";
        b0 = "j";
        c0 = "k";
        d0 = "l";
        e0 = "m";
        f0 = "n";
        g0 = "o";
        h0 = "p";
        i0 = "q";
        j0 = "r";
        k0 = "s";
        l0 = "t";
        m0 = "u";
        n0 = "v";
        o0 = "y";
    }

    public aj8(v54 v54Var, int i, i9a i9aVar, si8 si8Var, si8 si8Var2, int i2, di8 di8Var, int i3, boolean z, bpf bpfVar, dze dzeVar, int i4, xu6 xu6Var, float f, float f2, h10 h10Var, int i5, t33 t33Var, of3 of3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, xu6 xu6Var2, long j, long j2, long j3, w8f w8fVar, u8f u8fVar) {
        this.a = v54Var;
        this.b = i;
        this.c = i9aVar;
        this.d = si8Var;
        this.e = si8Var2;
        this.f = i2;
        this.g = di8Var;
        this.h = i3;
        this.i = z;
        this.l = bpfVar;
        this.j = dzeVar;
        this.k = i4;
        this.m = xu6Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = h10Var;
        this.r = t33Var;
        this.s = of3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = xu6Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = w8fVar;
        this.G = u8fVar;
    }

    public final aj8 a(w8f w8fVar) {
        dze dzeVar = this.j;
        boolean p = dzeVar.p();
        i9a i9aVar = this.c;
        d7i.q(p || i9aVar.a.b < dzeVar.o());
        return new aj8(this.a, this.b, i9aVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, dzeVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, w8fVar, this.G);
    }

    public final aj8 b(int i, int i2, boolean z) {
        int i3 = this.A;
        boolean z2 = i3 == 3 && z && i2 == 0;
        dze dzeVar = this.j;
        boolean p = dzeVar.p();
        i9a i9aVar = this.c;
        d7i.q(p || i9aVar.a.b < dzeVar.o());
        return new aj8(this.a, this.b, i9aVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, dzeVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final aj8 c(dze dzeVar, i9a i9aVar, int i) {
        d7i.q(dzeVar.p() || i9aVar.a.b < dzeVar.o());
        return new aj8(this.a, this.b, i9aVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, dzeVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final aj8 d(u8f u8fVar) {
        dze dzeVar = this.j;
        boolean p = dzeVar.p();
        i9a i9aVar = this.c;
        d7i.q(p || i9aVar.a.b < dzeVar.o());
        return new aj8(this.a, this.b, i9aVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, dzeVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, u8fVar);
    }

    public final aj8 e(pi8 pi8Var, boolean z, boolean z2) {
        float f;
        float f2;
        int i;
        boolean z3;
        int i2;
        boolean a = pi8Var.a(16);
        boolean a2 = pi8Var.a(17);
        i9a i9aVar = this.c;
        i9a a3 = i9aVar.a(a, a2);
        si8 b = this.d.b(a, a2);
        si8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        dze dzeVar = this.j;
        if (!a2 && a && !dzeVar.p()) {
            int i3 = i9aVar.a.b;
            if (dzeVar.o() != 1) {
                cze m = dzeVar.m(i3, new cze(), 0L);
                vp5 p = xp5.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    aze f3 = dzeVar.f(i4, new aze(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                dzeVar = new bze(xp5.u(m), p.g(), new int[]{0});
            }
        } else if (z || !a2) {
            dzeVar = dze.a;
        }
        dze dzeVar2 = dzeVar;
        xu6 xu6Var = !pi8Var.a(18) ? xu6.M : this.m;
        if (pi8Var.a(22)) {
            f = this.n;
            f2 = this.o;
        } else {
            f = 1.0f;
            f2 = 1.0f;
        }
        h10 h10Var = !pi8Var.a(21) ? h10.i : this.q;
        t33 t33Var = !pi8Var.a(28) ? t33.d : this.r;
        if (pi8Var.a(23)) {
            i = this.t;
            z3 = this.u;
        } else {
            i = 0;
            z3 = false;
        }
        xu6 xu6Var2 = !pi8Var.a(18) ? xu6.M : this.B;
        w8f w8fVar = (z2 || !pi8Var.a(30)) ? w8f.b : this.F;
        if (!dzeVar2.p() && a3.a.b >= dzeVar2.o()) {
            z4 = false;
        }
        d7i.q(z4);
        return new aj8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, dzeVar2, this.k, xu6Var, f, f2, h10Var, this.p, t33Var, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, xu6Var2, this.C, this.D, this.E, w8fVar, this.G);
    }

    public final Bundle f(int i) {
        Bundle bundle;
        int i2;
        boolean z;
        Bundle bundle2;
        ArrayList arrayList;
        int i3;
        aze azeVar;
        int i4;
        Bundle bundle3 = new Bundle();
        v54 v54Var = this.a;
        if (v54Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(v54.w, v54Var.a);
            bundle4.putLong(v54.x, v54Var.b);
            bundle4.putString(v54.y, v54Var.getMessage());
            bundle4.putBundle(v54.J, v54Var.c);
            Throwable cause = v54Var.getCause();
            if (cause != null) {
                bundle4.putString(v54.H, cause.getClass().getName());
                bundle4.putString(v54.I, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        i9a i9aVar = this.c;
        if (i < 3 || !i9aVar.equals(i9a.l)) {
            bundle3.putBundle(b0, i9aVar.b(i));
        }
        si8 si8Var = this.d;
        if (i < 3 || !i9a.k.a(si8Var)) {
            bundle3.putBundle(d0, si8Var.c(i));
        }
        si8 si8Var2 = this.e;
        if (i < 3 || !i9a.k.a(si8Var2)) {
            bundle3.putBundle(e0, si8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        di8 di8Var = di8.d;
        di8 di8Var2 = this.g;
        if (!di8Var2.equals(di8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(di8.e, di8Var2.a);
            bundle5.putFloat(di8.f, di8Var2.b);
            bundle3.putBundle(I, bundle5);
        }
        int i7 = this.h;
        if (i7 != 0) {
            bundle3.putInt(J, i7);
        }
        boolean z2 = this.i;
        if (z2) {
            bundle3.putBoolean(K, z2);
        }
        zye zyeVar = dze.a;
        dze dzeVar = this.j;
        boolean z3 = false;
        long j = 0;
        boolean z4 = true;
        if (dzeVar.equals(zyeVar)) {
            bundle = bundle3;
        } else {
            ArrayList arrayList2 = new ArrayList();
            int o = dzeVar.o();
            cze czeVar = new cze();
            int i8 = 0;
            while (i8 < o) {
                cze m = dzeVar.m(i8, czeVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!pu6.g.equals(m.b)) {
                    bundle6.putBundle(cze.r, m.b.b(i, z3));
                }
                long j2 = m.d;
                if (j2 != -9223372036854775807L) {
                    bundle6.putLong(cze.s, j2);
                }
                long j3 = m.e;
                if (j3 != -9223372036854775807L) {
                    bundle6.putLong(cze.t, j3);
                }
                long j4 = m.f;
                if (j4 != -9223372036854775807L) {
                    bundle6.putLong(cze.u, j4);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(cze.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(cze.w, z6);
                }
                ju6 ju6Var = m.i;
                if (ju6Var != null) {
                    bundle6.putBundle(cze.x, ju6Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(cze.y, z7);
                }
                long j5 = m.k;
                if (j5 != 0) {
                    bundle6.putLong(cze.z, j5);
                }
                long j6 = m.l;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(cze.A, j6);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(cze.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(cze.C, i10);
                }
                long j7 = m.o;
                if (j7 != 0) {
                    bundle6.putLong(cze.D, j7);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(cze.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = dzeVar.h();
            aze azeVar2 = new aze();
            int i11 = 0;
            while (i11 < h) {
                aze f = dzeVar.f(i11, azeVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(aze.g, i12);
                }
                long j8 = j;
                long j9 = f.d;
                if (j9 != -9223372036854775807L) {
                    bundle7.putLong(aze.h, j9);
                }
                long j10 = f.e;
                if (j10 != j8) {
                    bundle7.putLong(aze.i, j10);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(aze.j, z8);
                }
                ha haVar = ha.c;
                if (haVar.equals(haVar)) {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    azeVar = azeVar2;
                    i4 = i11;
                } else {
                    String str = aze.k;
                    Bundle bundle8 = new Bundle();
                    ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                    fa[] faVarArr = haVar.b;
                    i3 = h;
                    int length = faVarArr.length;
                    int i13 = 0;
                    while (i13 < length) {
                        int i14 = i13;
                        fa faVar = faVarArr[i14];
                        faVar.getClass();
                        int i15 = length;
                        Bundle bundle9 = new Bundle();
                        aze azeVar3 = azeVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(fa.h, j8);
                        bundle9.putInt(fa.i, faVar.a);
                        bundle9.putInt(fa.o, -1);
                        bundle9.putParcelableArrayList(fa.j, new ArrayList<>(Arrays.asList(faVar.b)));
                        String str2 = fa.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        pu6[] pu6VarArr = faVar.c;
                        int i16 = i11;
                        int length2 = pu6VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            pu6 pu6Var = pu6VarArr[i17];
                            int i18 = i17;
                            arrayList6.add(pu6Var == null ? null : pu6Var.b(i, true));
                            i17 = i18 + 1;
                        }
                        bundle9.putParcelableArrayList(str2, arrayList6);
                        bundle9.putIntArray(fa.k, faVar.d);
                        bundle9.putLongArray(fa.l, faVar.e);
                        bundle9.putLong(fa.m, 0L);
                        bundle9.putBoolean(fa.n, false);
                        bundle9.putStringArrayList(fa.q, new ArrayList<>(Arrays.asList(faVar.f)));
                        String str3 = fa.s;
                        ArrayList<? extends Parcelable> arrayList7 = new ArrayList<>();
                        for (ga gaVar : faVar.g) {
                            arrayList7.add(null);
                        }
                        bundle9.putParcelableArrayList(str3, arrayList7);
                        bundle9.putBoolean(fa.r, false);
                        arrayList4.add(bundle9);
                        i13 = i14 + 1;
                        length = i15;
                        azeVar2 = azeVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j8 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    azeVar = azeVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(ha.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(aze.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(aze.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                azeVar2 = azeVar;
                bundle3 = bundle2;
                arrayList2 = arrayList;
                j = 0;
                z4 = true;
            }
            Bundle bundle11 = bundle3;
            ArrayList arrayList8 = arrayList2;
            int[] iArr = new int[o];
            if (o > 0) {
                z = true;
                i2 = 0;
                iArr[0] = dzeVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = dzeVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(dze.b, new f41(arrayList8));
            bundle12.putBinder(dze.c, new f41(arrayList3));
            bundle12.putIntArray(dze.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        bpf bpfVar = bpf.d;
        bpf bpfVar2 = this.l;
        if (!bpfVar2.equals(bpfVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = bpfVar2.a;
            if (i21 != 0) {
                bundle13.putInt(bpf.e, i21);
            }
            int i22 = bpfVar2.b;
            if (i22 != 0) {
                bundle13.putInt(bpf.f, i22);
            }
            float f2 = bpfVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(bpf.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        xu6 xu6Var = xu6.M;
        xu6 xu6Var2 = this.m;
        if (!xu6Var2.equals(xu6Var)) {
            bundle.putBundle(N, xu6Var2.c(i));
        }
        float f3 = this.n;
        if (f3 != 1.0f) {
            bundle.putFloat(O, f3);
        }
        float f4 = this.o;
        if (f4 != 1.0f) {
            bundle.putFloat(P, f4);
        }
        int i23 = this.p;
        if (i23 != 0) {
            bundle.putInt(o0, i23);
        }
        h10 h10Var = h10.i;
        h10 h10Var2 = this.q;
        if (!h10Var2.equals(h10Var)) {
            Bundle bundle14 = new Bundle();
            int i24 = h10Var2.a;
            if (i24 != 0) {
                bundle14.putInt(h10.j, i24);
            }
            int i25 = h10Var2.b;
            if (i25 != 0) {
                bundle14.putInt(h10.k, i25);
            }
            int i26 = h10Var2.c;
            if (i26 != 1) {
                bundle14.putInt(h10.l, i26);
            }
            int i27 = h10Var2.d;
            if (i27 != 1) {
                bundle14.putInt(h10.m, i27);
            }
            int i28 = h10Var2.e;
            if (i28 != 0) {
                bundle14.putInt(h10.n, i28);
            }
            boolean z9 = h10Var2.f;
            if (z9) {
                bundle14.putBoolean(h10.o, z9);
            }
            boolean z10 = h10Var2.g;
            if (!z10) {
                bundle14.putBoolean(h10.p, z10);
            }
            bundle.putBundle(Q, bundle14);
        }
        t33 t33Var = t33.d;
        t33 t33Var2 = this.r;
        if (!t33Var2.equals(t33Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = t33.e;
            da9 da9Var = t33Var2.a;
            vp5 p = xp5.p();
            for (int i29 = 0; i29 < da9Var.d; i29++) {
                if (((s33) da9Var.get(i29)).d == null) {
                    p.c((s33) da9Var.get(i29));
                }
            }
            da9 g = p.g();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(g.d);
            sn4 listIterator = g.listIterator(0);
            while (listIterator.hasNext()) {
                s33 s33Var = (s33) listIterator.next();
                Bundle a = s33Var.a();
                Bitmap bitmap = s33Var.d;
                if (bitmap != null) {
                    a.putParcelable(s33.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(t33.f, t33Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        of3 of3Var = of3.c;
        of3 of3Var2 = this.s;
        if (!of3Var2.equals(of3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = of3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(of3.d, i30);
            }
            int i31 = of3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(of3.e, i31);
            }
            bundle.putBundle(R, bundle16);
        }
        int i32 = this.t;
        if (i32 != 0) {
            bundle.putInt(S, i32);
        }
        boolean z11 = this.u;
        if (z11) {
            bundle.putBoolean(T, z11);
        }
        boolean z12 = this.v;
        if (z12) {
            bundle.putBoolean(U, z12);
        }
        int i33 = this.w;
        if (i33 != 1) {
            bundle.putInt(V, i33);
        }
        int i34 = this.z;
        if (i34 != 0) {
            bundle.putInt(W, i34);
        }
        int i35 = this.A;
        if (i35 != 1) {
            bundle.putInt(X, i35);
        }
        boolean z13 = this.x;
        if (z13) {
            bundle.putBoolean(Y, z13);
        }
        boolean z14 = this.y;
        if (z14) {
            bundle.putBoolean(Z, z14);
        }
        xu6 xu6Var3 = xu6.M;
        xu6 xu6Var4 = this.B;
        if (!xu6Var4.equals(xu6Var3)) {
            bundle.putBundle(h0, xu6Var4.c(i));
        }
        long j11 = i < 6 ? 0L : 5000L;
        long j12 = this.C;
        if (j12 != j11) {
            bundle.putLong(i0, j12);
        }
        long j13 = i < 6 ? 0L : 15000L;
        long j14 = this.D;
        if (j14 != j13) {
            bundle.putLong(j0, j14);
        }
        long j15 = i < 6 ? 0L : 3000L;
        long j16 = this.E;
        if (j16 != j15) {
            bundle.putLong(k0, j16);
        }
        w8f w8fVar = w8f.b;
        w8f w8fVar2 = this.F;
        if (!w8fVar2.equals(w8fVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(w8f.c, e41.e(w8fVar2.a, new p41((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        u8f u8fVar = u8f.J;
        u8f u8fVar2 = this.G;
        if (!u8fVar2.equals(u8fVar)) {
            bundle.putBundle(l0, u8fVar2.c());
        }
        return bundle;
    }
}
