// default package

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gw8 {
    public static final gw8 H;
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
    public final f67 B;
    public final long C;
    public final long D;
    public final long E;
    public final u4e F;
    public final r4e G;
    public final bd4 a;
    public final int b;
    public final sra c;
    public final yv8 d;
    public final yv8 e;
    public final int f;
    public final jv8 g;
    public final int h;
    public final boolean i;
    public final nud j;
    public final int k;
    public final cle l;
    public final f67 m;
    public final float n;
    public final float o;
    public final int p;
    public final c20 q;
    public final f93 r;
    public final dl3 s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final boolean x;
    public final boolean y;
    public final int z;

    static {
        sra sraVar = sra.l;
        yv8 yv8Var = sra.k;
        jv8 jv8Var = jv8.d;
        cle cleVar = cle.d;
        jud judVar = nud.a;
        f67 f67Var = f67.M;
        H = new gw8(null, 0, sraVar, yv8Var, yv8Var, 0, jv8Var, 0, false, cleVar, judVar, 0, f67Var, 1.0f, 1.0f, c20.i, 0, f93.d, dl3.c, 0, false, false, 1, 0, 1, false, false, f67Var, 5000L, 15000L, 3000L, u4e.b, r4e.J);
        String str = ufe.a;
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

    public gw8(bd4 bd4Var, int i, sra sraVar, yv8 yv8Var, yv8 yv8Var2, int i2, jv8 jv8Var, int i3, boolean z, cle cleVar, nud nudVar, int i4, f67 f67Var, float f, float f2, c20 c20Var, int i5, f93 f93Var, dl3 dl3Var, int i6, boolean z2, boolean z3, int i7, int i8, int i9, boolean z4, boolean z5, f67 f67Var2, long j, long j2, long j3, u4e u4eVar, r4e r4eVar) {
        this.a = bd4Var;
        this.b = i;
        this.c = sraVar;
        this.d = yv8Var;
        this.e = yv8Var2;
        this.f = i2;
        this.g = jv8Var;
        this.h = i3;
        this.i = z;
        this.l = cleVar;
        this.j = nudVar;
        this.k = i4;
        this.m = f67Var;
        this.n = f;
        this.o = f2;
        this.p = i5;
        this.q = c20Var;
        this.r = f93Var;
        this.s = dl3Var;
        this.t = i6;
        this.u = z2;
        this.v = z3;
        this.w = i7;
        this.z = i8;
        this.A = i9;
        this.x = z4;
        this.y = z5;
        this.B = f67Var2;
        this.C = j;
        this.D = j2;
        this.E = j3;
        this.F = u4eVar;
        this.G = r4eVar;
    }

    public final gw8 a(u4e u4eVar) {
        nud nudVar = this.j;
        boolean p = nudVar.p();
        sra sraVar = this.c;
        v2h.q(p || sraVar.a.b < nudVar.o());
        return new gw8(this.a, this.b, sraVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, nudVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, u4eVar, this.G);
    }

    public final gw8 b(int i, int i2, boolean z) {
        int i3 = this.A;
        boolean z2 = i3 == 3 && z && i2 == 0;
        nud nudVar = this.j;
        boolean p = nudVar.p();
        sra sraVar = this.c;
        v2h.q(p || sraVar.a.b < nudVar.o());
        return new gw8(this.a, this.b, sraVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, nudVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, z, i, i2, i3, z2, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final gw8 c(nud nudVar, sra sraVar, int i) {
        v2h.q(nudVar.p() || sraVar.a.b < nudVar.o());
        return new gw8(this.a, this.b, sraVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, nudVar, i, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, this.G);
    }

    public final gw8 d(r4e r4eVar) {
        nud nudVar = this.j;
        boolean p = nudVar.p();
        sra sraVar = this.c;
        v2h.q(p || sraVar.a.b < nudVar.o());
        return new gw8(this.a, this.b, sraVar, this.d, this.e, this.f, this.g, this.h, this.i, this.l, nudVar, this.k, this.m, this.n, this.o, this.q, this.p, this.r, this.s, this.t, this.u, this.v, this.w, this.z, this.A, this.x, this.y, this.B, this.C, this.D, this.E, this.F, r4eVar);
    }

    public final gw8 e(vv8 vv8Var, boolean z, boolean z2) {
        float f;
        float f2;
        int i;
        boolean z3;
        int i2;
        boolean a = vv8Var.a(16);
        boolean a2 = vv8Var.a(17);
        sra sraVar = this.c;
        sra a3 = sraVar.a(a, a2);
        yv8 b = this.d.b(a, a2);
        yv8 b2 = this.e.b(a, a2);
        boolean z4 = true;
        nud nudVar = this.j;
        if (!a2 && a && !nudVar.p()) {
            int i3 = sraVar.a.b;
            if (nudVar.o() != 1) {
                mud m = nudVar.m(i3, new mud(), 0L);
                p06 p = r06.p();
                int i4 = m.m;
                while (true) {
                    i2 = m.n;
                    if (i4 > i2) {
                        break;
                    }
                    kud f3 = nudVar.f(i4, new kud(), true);
                    f3.c = 0;
                    p.c(f3);
                    i4++;
                }
                m.n = i2 - m.m;
                m.m = 0;
                nudVar = new lud(r06.u(m), p.g(), new int[]{0});
            }
        } else if (z || !a2) {
            nudVar = nud.a;
        }
        nud nudVar2 = nudVar;
        f67 f67Var = !vv8Var.a(18) ? f67.M : this.m;
        if (vv8Var.a(22)) {
            f = this.n;
            f2 = this.o;
        } else {
            f = 1.0f;
            f2 = 1.0f;
        }
        c20 c20Var = !vv8Var.a(21) ? c20.i : this.q;
        f93 f93Var = !vv8Var.a(28) ? f93.d : this.r;
        if (vv8Var.a(23)) {
            i = this.t;
            z3 = this.u;
        } else {
            i = 0;
            z3 = false;
        }
        f67 f67Var2 = !vv8Var.a(18) ? f67.M : this.B;
        u4e u4eVar = (z2 || !vv8Var.a(30)) ? u4e.b : this.F;
        if (!nudVar2.p() && a3.a.b >= nudVar2.o()) {
            z4 = false;
        }
        v2h.q(z4);
        return new gw8(this.a, this.b, a3, b, b2, this.f, this.g, this.h, this.i, this.l, nudVar2, this.k, f67Var, f, f2, c20Var, this.p, f93Var, this.s, i, z3, this.v, this.w, this.z, this.A, this.x, this.y, f67Var2, this.C, this.D, this.E, u4eVar, this.G);
    }

    public final Bundle f(int i) {
        Bundle bundle;
        int i2;
        boolean z;
        Bundle bundle2;
        ArrayList arrayList;
        int i3;
        kud kudVar;
        int i4;
        Bundle bundle3 = new Bundle();
        bd4 bd4Var = this.a;
        if (bd4Var != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(bd4.w, bd4Var.a);
            bundle4.putLong(bd4.x, bd4Var.b);
            bundle4.putString(bd4.y, bd4Var.getMessage());
            bundle4.putBundle(bd4.J, bd4Var.c);
            Throwable cause = bd4Var.getCause();
            if (cause != null) {
                bundle4.putString(bd4.H, cause.getClass().getName());
                bundle4.putString(bd4.I, cause.getMessage());
            }
            bundle3.putBundle(a0, bundle4);
        }
        int i5 = this.b;
        if (i5 != 0) {
            bundle3.putInt(c0, i5);
        }
        sra sraVar = this.c;
        if (i < 3 || !sraVar.equals(sra.l)) {
            bundle3.putBundle(b0, sraVar.b(i));
        }
        yv8 yv8Var = this.d;
        if (i < 3 || !sra.k.a(yv8Var)) {
            bundle3.putBundle(d0, yv8Var.c(i));
        }
        yv8 yv8Var2 = this.e;
        if (i < 3 || !sra.k.a(yv8Var2)) {
            bundle3.putBundle(e0, yv8Var2.c(i));
        }
        int i6 = this.f;
        if (i6 != 0) {
            bundle3.putInt(f0, i6);
        }
        jv8 jv8Var = jv8.d;
        jv8 jv8Var2 = this.g;
        if (!jv8Var2.equals(jv8Var)) {
            Bundle bundle5 = new Bundle();
            bundle5.putFloat(jv8.e, jv8Var2.a);
            bundle5.putFloat(jv8.f, jv8Var2.b);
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
        jud judVar = nud.a;
        nud nudVar = this.j;
        boolean z3 = false;
        long j = 0;
        boolean z4 = true;
        if (nudVar.equals(judVar)) {
            bundle = bundle3;
        } else {
            ArrayList arrayList2 = new ArrayList();
            int o = nudVar.o();
            mud mudVar = new mud();
            int i8 = 0;
            while (i8 < o) {
                mud m = nudVar.m(i8, mudVar, 0L);
                m.getClass();
                Bundle bundle6 = new Bundle();
                if (!x57.g.equals(m.b)) {
                    bundle6.putBundle(mud.r, m.b.b(i, z3));
                }
                long j2 = m.d;
                if (j2 != -9223372036854775807L) {
                    bundle6.putLong(mud.s, j2);
                }
                long j3 = m.e;
                if (j3 != -9223372036854775807L) {
                    bundle6.putLong(mud.t, j3);
                }
                long j4 = m.f;
                if (j4 != -9223372036854775807L) {
                    bundle6.putLong(mud.u, j4);
                }
                boolean z5 = m.g;
                if (z5) {
                    bundle6.putBoolean(mud.v, z5);
                }
                boolean z6 = m.h;
                if (z6) {
                    bundle6.putBoolean(mud.w, z6);
                }
                r57 r57Var = m.i;
                if (r57Var != null) {
                    bundle6.putBundle(mud.x, r57Var.b());
                }
                boolean z7 = m.j;
                if (z7) {
                    bundle6.putBoolean(mud.y, z7);
                }
                long j5 = m.k;
                if (j5 != 0) {
                    bundle6.putLong(mud.z, j5);
                }
                long j6 = m.l;
                if (j6 != -9223372036854775807L) {
                    bundle6.putLong(mud.A, j6);
                }
                int i9 = m.m;
                if (i9 != 0) {
                    bundle6.putInt(mud.B, i9);
                }
                int i10 = m.n;
                if (i10 != 0) {
                    bundle6.putInt(mud.C, i10);
                }
                long j7 = m.o;
                if (j7 != 0) {
                    bundle6.putLong(mud.D, j7);
                }
                Object obj = m.a;
                if (obj instanceof String) {
                    bundle6.putString(mud.E, (String) obj);
                }
                arrayList2.add(bundle6);
                i8++;
                z3 = false;
            }
            ArrayList arrayList3 = new ArrayList();
            int h = nudVar.h();
            kud kudVar2 = new kud();
            int i11 = 0;
            while (i11 < h) {
                kud f = nudVar.f(i11, kudVar2, z4);
                f.getClass();
                Bundle bundle7 = new Bundle();
                int i12 = f.c;
                if (i12 != 0) {
                    bundle7.putInt(kud.g, i12);
                }
                long j8 = j;
                long j9 = f.d;
                if (j9 != -9223372036854775807L) {
                    bundle7.putLong(kud.h, j9);
                }
                long j10 = f.e;
                if (j10 != j8) {
                    bundle7.putLong(kud.i, j10);
                }
                boolean z8 = f.f;
                if (z8) {
                    bundle7.putBoolean(kud.j, z8);
                }
                ha haVar = ha.c;
                if (haVar.equals(haVar)) {
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    i3 = h;
                    kudVar = kudVar2;
                    i4 = i11;
                } else {
                    String str = kud.k;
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
                        kud kudVar3 = kudVar2;
                        Bundle bundle10 = bundle3;
                        ArrayList arrayList5 = arrayList2;
                        bundle9.putLong(fa.h, j8);
                        bundle9.putInt(fa.i, faVar.a);
                        bundle9.putInt(fa.o, -1);
                        bundle9.putParcelableArrayList(fa.j, new ArrayList<>(Arrays.asList(faVar.b)));
                        String str2 = fa.p;
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        x57[] x57VarArr = faVar.c;
                        int i16 = i11;
                        int length2 = x57VarArr.length;
                        int i17 = 0;
                        while (i17 < length2) {
                            x57 x57Var = x57VarArr[i17];
                            int i18 = i17;
                            arrayList6.add(x57Var == null ? null : x57Var.b(i, true));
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
                        kudVar2 = kudVar3;
                        bundle3 = bundle10;
                        arrayList2 = arrayList5;
                        i11 = i16;
                        j8 = 0;
                    }
                    bundle2 = bundle3;
                    arrayList = arrayList2;
                    kudVar = kudVar2;
                    i4 = i11;
                    if (!arrayList4.isEmpty()) {
                        bundle8.putParcelableArrayList(ha.e, arrayList4);
                    }
                    bundle7.putBundle(str, bundle8);
                }
                Object obj2 = f.a;
                if (obj2 instanceof String) {
                    bundle7.putString(kud.l, (String) obj2);
                }
                Object obj3 = f.b;
                if (obj3 instanceof String) {
                    bundle7.putString(kud.m, (String) obj3);
                }
                arrayList3.add(bundle7);
                i11 = i4 + 1;
                h = i3;
                kudVar2 = kudVar;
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
                iArr[0] = nudVar.a(true);
            } else {
                i2 = 0;
                z = true;
            }
            int i19 = z ? 1 : 0;
            while (i19 < o) {
                iArr[i19] = nudVar.e(iArr[i19 - 1], i2, z);
                i19++;
                i2 = 0;
                z = true;
            }
            Bundle bundle12 = new Bundle();
            bundle12.putBinder(nud.b, new y51(arrayList8));
            bundle12.putBinder(nud.c, new y51(arrayList3));
            bundle12.putIntArray(nud.d, iArr);
            bundle = bundle11;
            bundle.putBundle(L, bundle12);
        }
        int i20 = this.k;
        if (i20 != 0) {
            bundle.putInt(n0, i20);
        }
        cle cleVar = cle.d;
        cle cleVar2 = this.l;
        if (!cleVar2.equals(cleVar)) {
            Bundle bundle13 = new Bundle();
            int i21 = cleVar2.a;
            if (i21 != 0) {
                bundle13.putInt(cle.e, i21);
            }
            int i22 = cleVar2.b;
            if (i22 != 0) {
                bundle13.putInt(cle.f, i22);
            }
            float f2 = cleVar2.c;
            if (f2 != 1.0f) {
                bundle13.putFloat(cle.g, f2);
            }
            bundle.putBundle(M, bundle13);
        }
        f67 f67Var = f67.M;
        f67 f67Var2 = this.m;
        if (!f67Var2.equals(f67Var)) {
            bundle.putBundle(N, f67Var2.c(i));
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
        c20 c20Var = c20.i;
        c20 c20Var2 = this.q;
        if (!c20Var2.equals(c20Var)) {
            Bundle bundle14 = new Bundle();
            int i24 = c20Var2.a;
            if (i24 != 0) {
                bundle14.putInt(c20.j, i24);
            }
            int i25 = c20Var2.b;
            if (i25 != 0) {
                bundle14.putInt(c20.k, i25);
            }
            int i26 = c20Var2.c;
            if (i26 != 1) {
                bundle14.putInt(c20.l, i26);
            }
            int i27 = c20Var2.d;
            if (i27 != 1) {
                bundle14.putInt(c20.m, i27);
            }
            int i28 = c20Var2.e;
            if (i28 != 0) {
                bundle14.putInt(c20.n, i28);
            }
            boolean z9 = c20Var2.f;
            if (z9) {
                bundle14.putBoolean(c20.o, z9);
            }
            boolean z10 = c20Var2.g;
            if (!z10) {
                bundle14.putBoolean(c20.p, z10);
            }
            bundle.putBundle(Q, bundle14);
        }
        f93 f93Var = f93.d;
        f93 f93Var2 = this.r;
        if (!f93Var2.equals(f93Var)) {
            Bundle bundle15 = new Bundle();
            String str4 = f93.e;
            up9 up9Var = f93Var2.a;
            p06 p = r06.p();
            for (int i29 = 0; i29 < up9Var.d; i29++) {
                if (((e93) up9Var.get(i29)).d == null) {
                    p.c((e93) up9Var.get(i29));
                }
            }
            up9 g = p.g();
            ArrayList<? extends Parcelable> arrayList9 = new ArrayList<>(g.d);
            uv4 listIterator = g.listIterator(0);
            while (listIterator.hasNext()) {
                e93 e93Var = (e93) listIterator.next();
                Bundle a = e93Var.a();
                Bitmap bitmap = e93Var.d;
                if (bitmap != null) {
                    a.putParcelable(e93.w, bitmap);
                }
                arrayList9.add(a);
            }
            bundle15.putParcelableArrayList(str4, arrayList9);
            bundle15.putLong(f93.f, f93Var2.b);
            bundle.putBundle(g0, bundle15);
        }
        dl3 dl3Var = dl3.c;
        dl3 dl3Var2 = this.s;
        if (!dl3Var2.equals(dl3Var)) {
            Bundle bundle16 = new Bundle();
            int i30 = dl3Var2.a;
            if (i30 != 0) {
                bundle16.putInt(dl3.d, i30);
            }
            int i31 = dl3Var2.b;
            if (i31 != 0) {
                bundle16.putInt(dl3.e, i31);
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
        f67 f67Var3 = f67.M;
        f67 f67Var4 = this.B;
        if (!f67Var4.equals(f67Var3)) {
            bundle.putBundle(h0, f67Var4.c(i));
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
        u4e u4eVar = u4e.b;
        u4e u4eVar2 = this.F;
        if (!u4eVar2.equals(u4eVar)) {
            Bundle bundle17 = new Bundle();
            bundle17.putParcelableArrayList(u4e.c, x51.e(u4eVar2.a, new i61((byte) 20)));
            bundle.putBundle(m0, bundle17);
        }
        r4e r4eVar = r4e.J;
        r4e r4eVar2 = this.G;
        if (!r4eVar2.equals(r4eVar)) {
            bundle.putBundle(l0, r4eVar2.c());
        }
        return bundle;
    }
}
