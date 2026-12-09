// default package

import android.os.RemoteException;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class eu6 implements co8 {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;

    public eu6(q37 q37Var, po8 po8Var) {
        this.b = new WeakReference(q37Var);
        this.c = new WeakReference(po8Var);
    }

    @Override // co8
    public final void A(int i, do8 do8Var, do8 do8Var2) {
        oac oacVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                fu6 fu6Var = (fu6) obj;
                if (i == 1) {
                    long j = fu6Var.c;
                    if (j != -9223372036854775807L) {
                        fu6Var.c(j, do8Var.f);
                    }
                    fu6Var.c = ((b94) this.b).g() ? do8Var2.f : -9223372036854775807L;
                    bm.r(fu6Var.e);
                    break;
                }
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    if (((po8) ((WeakReference) obj).get()) != null) {
                        lo8 lo8Var = a.s;
                        n84 n84Var = lo8Var.a;
                        int i2 = lo8Var.b;
                        dia diaVar = lo8Var.c;
                        pn8 pn8Var = lo8Var.g;
                        int i3 = lo8Var.h;
                        boolean z2 = lo8Var.i;
                        o0c o0cVar = lo8Var.j;
                        int i4 = lo8Var.k;
                        zoc zocVar = lo8Var.l;
                        gz6 gz6Var = lo8Var.m;
                        float f = lo8Var.n;
                        float f2 = lo8Var.o;
                        int i5 = lo8Var.p;
                        y00 y00Var = lo8Var.q;
                        w63 w63Var = lo8Var.r;
                        gh3 gh3Var = lo8Var.s;
                        int i6 = lo8Var.t;
                        boolean z3 = lo8Var.u;
                        boolean z4 = lo8Var.v;
                        int i7 = lo8Var.w;
                        boolean z5 = lo8Var.x;
                        boolean z6 = lo8Var.y;
                        int i8 = lo8Var.z;
                        int i9 = lo8Var.A;
                        gz6 gz6Var2 = lo8Var.B;
                        long j2 = lo8Var.C;
                        long j3 = lo8Var.D;
                        long j4 = lo8Var.E;
                        rac racVar = lo8Var.F;
                        oac oacVar2 = lo8Var.G;
                        try {
                            if (!o0cVar.p()) {
                                oacVar = oacVar2;
                                if (diaVar.a.b >= o0cVar.o()) {
                                    z = false;
                                    p5f.p(z);
                                    a.s = new lo8(n84Var, i2, diaVar, do8Var, do8Var2, i, pn8Var, i3, z2, zocVar, o0cVar, i4, gz6Var, f, f2, y00Var, i5, w63Var, gh3Var, i6, z3, z4, i7, i8, i9, z5, z6, gz6Var2, j2, j3, j4, racVar, oacVar);
                                    a.c.a(true, true);
                                    i47 i47Var = (i47) a.h.l.e;
                                    q37 q37Var = i47Var.j;
                                    q37Var.t();
                                    i47Var.q0(q37Var.t);
                                    break;
                                }
                            } else {
                                oacVar = oacVar2;
                            }
                            i47 i47Var2 = (i47) a.h.l.e;
                            q37 q37Var2 = i47Var2.j;
                            q37Var2.t();
                            i47Var2.q0(q37Var2.t);
                        } catch (RemoteException e) {
                            ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        z = true;
                        p5f.p(z);
                        a.s = new lo8(n84Var, i2, diaVar, do8Var, do8Var2, i, pn8Var, i3, z2, zocVar, o0cVar, i4, gz6Var, f, f2, y00Var, i5, w63Var, gh3Var, i6, z3, z4, i7, i8, i9, z5, z6, gz6Var2, j2, j3, j4, racVar, oacVar);
                        a.c.a(true, true);
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void B(gz6 gz6Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    if (((po8) ((WeakReference) this.c).get()) != null) {
                        lo8 lo8Var = a.s;
                        n84 n84Var = lo8Var.a;
                        int i = lo8Var.b;
                        dia diaVar = lo8Var.c;
                        do8 do8Var = lo8Var.d;
                        do8 do8Var2 = lo8Var.e;
                        int i2 = lo8Var.f;
                        pn8 pn8Var = lo8Var.g;
                        int i3 = lo8Var.h;
                        boolean z = lo8Var.i;
                        o0c o0cVar = lo8Var.j;
                        int i4 = lo8Var.k;
                        zoc zocVar = lo8Var.l;
                        gz6 gz6Var2 = lo8Var.m;
                        float f = lo8Var.n;
                        float f2 = lo8Var.o;
                        int i5 = lo8Var.p;
                        y00 y00Var = lo8Var.q;
                        w63 w63Var = lo8Var.r;
                        gh3 gh3Var = lo8Var.s;
                        int i6 = lo8Var.t;
                        boolean z2 = lo8Var.u;
                        boolean z3 = lo8Var.v;
                        int i7 = lo8Var.w;
                        boolean z4 = lo8Var.x;
                        boolean z5 = lo8Var.y;
                        int i8 = lo8Var.z;
                        int i9 = lo8Var.A;
                        long j = lo8Var.C;
                        long j2 = lo8Var.D;
                        long j3 = lo8Var.E;
                        rac racVar = lo8Var.F;
                        oac oacVar = lo8Var.G;
                        p5f.p(o0cVar.p() || diaVar.a.b < o0cVar.o());
                        a.s = new lo8(n84Var, i, diaVar, do8Var, do8Var2, i2, pn8Var, i3, z, zocVar, o0cVar, i4, gz6Var2, f, f2, y00Var, i5, w63Var, gh3Var, i6, z2, z3, i7, i8, i9, z4, z5, gz6Var, j, j2, j3, racVar, oacVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.v();
                            break;
                        } catch (RemoteException e) {
                            ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void C(gz6 gz6Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    lo8 lo8Var = a.s;
                    n84 n84Var = lo8Var.a;
                    int i = lo8Var.b;
                    dia diaVar = lo8Var.c;
                    do8 do8Var = lo8Var.d;
                    do8 do8Var2 = lo8Var.e;
                    int i2 = lo8Var.f;
                    pn8 pn8Var = lo8Var.g;
                    int i3 = lo8Var.h;
                    boolean z = lo8Var.i;
                    o0c o0cVar = lo8Var.j;
                    int i4 = lo8Var.k;
                    zoc zocVar = lo8Var.l;
                    float f = lo8Var.n;
                    float f2 = lo8Var.o;
                    int i5 = lo8Var.p;
                    y00 y00Var = lo8Var.q;
                    w63 w63Var = lo8Var.r;
                    gh3 gh3Var = lo8Var.s;
                    int i6 = lo8Var.t;
                    boolean z2 = lo8Var.u;
                    boolean z3 = lo8Var.v;
                    int i7 = lo8Var.w;
                    boolean z4 = lo8Var.x;
                    boolean z5 = lo8Var.y;
                    int i8 = lo8Var.z;
                    int i9 = lo8Var.A;
                    gz6 gz6Var2 = lo8Var.B;
                    long j = lo8Var.C;
                    long j2 = lo8Var.D;
                    long j3 = lo8Var.E;
                    rac racVar = lo8Var.F;
                    oac oacVar = lo8Var.G;
                    p5f.p(o0cVar.p() || diaVar.a.b < o0cVar.o());
                    a.s = new lo8(n84Var, i, diaVar, do8Var, do8Var2, i2, pn8Var, i3, z, zocVar, o0cVar, i4, gz6Var, f, f2, y00Var, i5, w63Var, gh3Var, i6, z2, z3, i7, i8, i9, z4, z5, gz6Var2, j, j2, j3, racVar, oacVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.q(gz6Var);
                        break;
                    } catch (RemoteException e) {
                        ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void D(o0c o0cVar, int i) {
        oac oacVar;
        boolean z;
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    po8 po8Var = (po8) ((WeakReference) this.c).get();
                    if (po8Var != null) {
                        dia R0 = po8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            lo8 lo8Var = a.s;
                            n84 n84Var = lo8Var.a;
                            int i2 = lo8Var.b;
                            dia diaVar = lo8Var.c;
                            int i3 = lo8Var.f;
                            pn8 pn8Var = lo8Var.g;
                            int i4 = lo8Var.h;
                            boolean z2 = lo8Var.i;
                            o0c o0cVar2 = lo8Var.j;
                            int i5 = lo8Var.k;
                            zoc zocVar = lo8Var.l;
                            gz6 gz6Var = lo8Var.m;
                            float f = lo8Var.n;
                            float f2 = lo8Var.o;
                            int i6 = lo8Var.p;
                            y00 y00Var = lo8Var.q;
                            w63 w63Var = lo8Var.r;
                            gh3 gh3Var = lo8Var.s;
                            int i7 = lo8Var.t;
                            boolean z3 = lo8Var.u;
                            boolean z4 = lo8Var.v;
                            int i8 = lo8Var.w;
                            boolean z5 = lo8Var.x;
                            boolean z6 = lo8Var.y;
                            int i9 = lo8Var.z;
                            int i10 = lo8Var.A;
                            gz6 gz6Var2 = lo8Var.B;
                            long j = lo8Var.C;
                            long j2 = lo8Var.D;
                            long j3 = lo8Var.E;
                            rac racVar = lo8Var.F;
                            oac oacVar2 = lo8Var.G;
                            do8 do8Var = lo8Var.e;
                            do8 do8Var2 = R0.a;
                            if (o0cVar2.p()) {
                                oacVar = oacVar2;
                            } else {
                                oacVar = oacVar2;
                                if (diaVar.a.b >= o0cVar2.o()) {
                                    z = false;
                                    p5f.p(z);
                                    a.s = new lo8(n84Var, i2, diaVar, do8Var, do8Var2, i3, pn8Var, i4, z2, zocVar, o0cVar2, i5, gz6Var, f, f2, y00Var, i6, w63Var, gh3Var, i7, z3, z4, i8, i9, i10, z5, z6, gz6Var2, j, j2, j3, racVar, oacVar);
                                }
                            }
                            z = true;
                            p5f.p(z);
                            a.s = new lo8(n84Var, i2, diaVar, do8Var, do8Var2, i3, pn8Var, i4, z2, zocVar, o0cVar2, i5, gz6Var, f, f2, y00Var, i6, w63Var, gh3Var, i7, z3, z4, i8, i9, i10, z5, z6, gz6Var2, j, j2, j3, racVar, oacVar);
                        }
                        a.s = a.s.c(o0cVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.t(o0cVar);
                            break;
                        } catch (RemoteException e) {
                            ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void E(n84 n84Var) {
        byte b = this.a;
    }

    @Override // co8
    public final void F(n84 n84Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    if (((po8) ((WeakReference) this.c).get()) != null) {
                        lo8 lo8Var = a.s;
                        int i = lo8Var.b;
                        dia diaVar = lo8Var.c;
                        do8 do8Var = lo8Var.d;
                        do8 do8Var2 = lo8Var.e;
                        int i2 = lo8Var.f;
                        pn8 pn8Var = lo8Var.g;
                        int i3 = lo8Var.h;
                        boolean z = lo8Var.i;
                        o0c o0cVar = lo8Var.j;
                        int i4 = lo8Var.k;
                        zoc zocVar = lo8Var.l;
                        gz6 gz6Var = lo8Var.m;
                        float f = lo8Var.n;
                        float f2 = lo8Var.o;
                        int i5 = lo8Var.p;
                        y00 y00Var = lo8Var.q;
                        w63 w63Var = lo8Var.r;
                        gh3 gh3Var = lo8Var.s;
                        int i6 = lo8Var.t;
                        boolean z2 = lo8Var.u;
                        boolean z3 = lo8Var.v;
                        int i7 = lo8Var.w;
                        boolean z4 = lo8Var.x;
                        boolean z5 = lo8Var.y;
                        int i8 = lo8Var.z;
                        int i9 = lo8Var.A;
                        gz6 gz6Var2 = lo8Var.B;
                        long j = lo8Var.C;
                        long j2 = lo8Var.D;
                        long j3 = lo8Var.E;
                        rac racVar = lo8Var.F;
                        oac oacVar = lo8Var.G;
                        p5f.p(o0cVar.p() || diaVar.a.b < o0cVar.o());
                        a.s = new lo8(n84Var, i, diaVar, do8Var, do8Var2, i2, pn8Var, i3, z, zocVar, o0cVar, i4, gz6Var, f, f2, y00Var, i5, w63Var, gh3Var, i6, z2, z3, i7, i8, i9, z4, z5, gz6Var2, j, j2, j3, racVar, oacVar);
                        a.c.a(true, true);
                        try {
                            i47 i47Var = (i47) a.h.l.e;
                            q37 q37Var = i47Var.j;
                            q37Var.t();
                            i47Var.q0(q37Var.t);
                            break;
                        } catch (RemoteException e) {
                            ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void G(mh9 mh9Var) {
        byte b = this.a;
    }

    @Override // co8
    public final void H(int i, boolean z) {
        byte b = this.a;
    }

    @Override // co8
    public final void J(pn8 pn8Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    if (((po8) ((WeakReference) this.c).get()) != null) {
                        lo8 lo8Var = a.s;
                        n84 n84Var = lo8Var.a;
                        int i = lo8Var.b;
                        dia diaVar = lo8Var.c;
                        do8 do8Var = lo8Var.d;
                        do8 do8Var2 = lo8Var.e;
                        int i2 = lo8Var.f;
                        int i3 = lo8Var.h;
                        boolean z = lo8Var.i;
                        o0c o0cVar = lo8Var.j;
                        int i4 = lo8Var.k;
                        zoc zocVar = lo8Var.l;
                        gz6 gz6Var = lo8Var.m;
                        float f = lo8Var.n;
                        float f2 = lo8Var.o;
                        int i5 = lo8Var.p;
                        y00 y00Var = lo8Var.q;
                        w63 w63Var = lo8Var.r;
                        gh3 gh3Var = lo8Var.s;
                        int i6 = lo8Var.t;
                        boolean z2 = lo8Var.u;
                        boolean z3 = lo8Var.v;
                        int i7 = lo8Var.w;
                        boolean z4 = lo8Var.x;
                        boolean z5 = lo8Var.y;
                        int i8 = lo8Var.z;
                        int i9 = lo8Var.A;
                        gz6 gz6Var2 = lo8Var.B;
                        long j = lo8Var.C;
                        long j2 = lo8Var.D;
                        long j3 = lo8Var.E;
                        rac racVar = lo8Var.F;
                        oac oacVar = lo8Var.G;
                        p5f.p(o0cVar.p() || diaVar.a.b < o0cVar.o());
                        a.s = new lo8(n84Var, i, diaVar, do8Var, do8Var2, i2, pn8Var, i3, z, zocVar, o0cVar, i4, gz6Var, f, f2, y00Var, i5, w63Var, gh3Var, i6, z2, z3, i7, i8, i9, z4, z5, gz6Var2, j, j2, j3, racVar, oacVar);
                        a.c.a(true, true);
                        try {
                            i47 i47Var = (i47) a.h.l.e;
                            q37 q37Var = i47Var.j;
                            q37Var.t();
                            i47Var.q0(q37Var.t);
                            break;
                        } catch (RemoteException e) {
                            ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void K(ao8 ao8Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    if (((po8) ((WeakReference) this.c).get()) != null) {
                        a.f(ao8Var);
                        break;
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void L(xl7 xl7Var) {
        byte b = this.a;
    }

    @Override // co8
    public final void M(int i, int i2) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    if (((po8) ((WeakReference) this.c).get()) != null) {
                        a.d(new um0(i, i2, (byte) 3));
                        break;
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void P(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                b94 b94Var = (b94) this.b;
                fu6 fu6Var = (fu6) obj;
                l66 l66Var = fu6Var.e;
                if (z) {
                    fu6Var.c = b94Var.k();
                } else {
                    long k = b94Var.k();
                    long j = fu6Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        fu6Var.c(j, k);
                    }
                    fu6Var.c = -9223372036854775807L;
                }
                bm.r(l66Var);
                if (!z) {
                    bm.g3(l66Var, 60000L);
                    break;
                }
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    if (((po8) ((WeakReference) obj).get()) != null) {
                        lo8 lo8Var = a.s;
                        n84 n84Var = lo8Var.a;
                        int i = lo8Var.b;
                        dia diaVar = lo8Var.c;
                        do8 do8Var = lo8Var.d;
                        do8 do8Var2 = lo8Var.e;
                        int i2 = lo8Var.f;
                        pn8 pn8Var = lo8Var.g;
                        int i3 = lo8Var.h;
                        boolean z2 = lo8Var.i;
                        o0c o0cVar = lo8Var.j;
                        int i4 = lo8Var.k;
                        zoc zocVar = lo8Var.l;
                        gz6 gz6Var = lo8Var.m;
                        float f = lo8Var.n;
                        float f2 = lo8Var.o;
                        int i5 = lo8Var.p;
                        y00 y00Var = lo8Var.q;
                        w63 w63Var = lo8Var.r;
                        gh3 gh3Var = lo8Var.s;
                        int i6 = lo8Var.t;
                        boolean z3 = lo8Var.u;
                        boolean z4 = lo8Var.v;
                        int i7 = lo8Var.w;
                        boolean z5 = lo8Var.y;
                        int i8 = lo8Var.z;
                        int i9 = lo8Var.A;
                        gz6 gz6Var2 = lo8Var.B;
                        long j2 = lo8Var.C;
                        long j3 = lo8Var.D;
                        long j4 = lo8Var.E;
                        rac racVar = lo8Var.F;
                        oac oacVar = lo8Var.G;
                        p5f.p(o0cVar.p() || diaVar.a.b < o0cVar.o());
                        a.s = new lo8(n84Var, i, diaVar, do8Var, do8Var2, i2, pn8Var, i3, z2, zocVar, o0cVar, i4, gz6Var, f, f2, y00Var, i5, w63Var, gh3Var, i6, z3, z4, i7, i8, i9, z, z5, gz6Var2, j2, j3, j4, racVar, oacVar);
                        a.c.a(true, true);
                        try {
                            i47 i47Var = (i47) a.h.l.e;
                            q37 q37Var = i47Var.j;
                            q37Var.t();
                            i47Var.q0(q37Var.t);
                        } catch (RemoteException e) {
                            ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        break;
                    }
                }
                break;
        }
    }

    public final q37 a() {
        return (q37) ((WeakReference) this.b).get();
    }

    @Override // co8
    public final void b(zoc zocVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    lo8 lo8Var = a.s;
                    n84 n84Var = lo8Var.a;
                    int i = lo8Var.b;
                    dia diaVar = lo8Var.c;
                    do8 do8Var = lo8Var.d;
                    do8 do8Var2 = lo8Var.e;
                    int i2 = lo8Var.f;
                    pn8 pn8Var = lo8Var.g;
                    int i3 = lo8Var.h;
                    boolean z = lo8Var.i;
                    o0c o0cVar = lo8Var.j;
                    int i4 = lo8Var.k;
                    gz6 gz6Var = lo8Var.m;
                    float f = lo8Var.n;
                    float f2 = lo8Var.o;
                    int i5 = lo8Var.p;
                    y00 y00Var = lo8Var.q;
                    w63 w63Var = lo8Var.r;
                    gh3 gh3Var = lo8Var.s;
                    int i6 = lo8Var.t;
                    boolean z2 = lo8Var.u;
                    boolean z3 = lo8Var.v;
                    int i7 = lo8Var.w;
                    boolean z4 = lo8Var.x;
                    boolean z5 = lo8Var.y;
                    int i8 = lo8Var.z;
                    int i9 = lo8Var.A;
                    gz6 gz6Var2 = lo8Var.B;
                    long j = lo8Var.C;
                    long j2 = lo8Var.D;
                    long j3 = lo8Var.E;
                    rac racVar = lo8Var.F;
                    oac oacVar = lo8Var.G;
                    p5f.p(o0cVar.p() || diaVar.a.b < o0cVar.o());
                    a.s = new lo8(n84Var, i, diaVar, do8Var, do8Var2, i2, pn8Var, i3, z, zocVar, o0cVar, i4, gz6Var, f, f2, y00Var, i5, w63Var, gh3Var, i6, z2, z3, i7, i8, i9, z4, z5, gz6Var2, j, j2, j3, racVar, oacVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        break;
                    } catch (RemoteException e) {
                        ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void c(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    if (((po8) ((WeakReference) this.c).get()) != null) {
                        lo8 lo8Var = a.s;
                        a.s = lo8Var.b(lo8Var.w, i, lo8Var.v);
                        a.c.a(true, true);
                        try {
                            i47 i47Var = (i47) a.h.l.e;
                            q37 q37Var = i47Var.j;
                            q37Var.t();
                            i47Var.q0(q37Var.t);
                            break;
                        } catch (RemoteException e) {
                            ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void d(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    if (((po8) ((WeakReference) this.c).get()) != null) {
                        lo8 lo8Var = a.s;
                        n84 n84Var = lo8Var.a;
                        int i2 = lo8Var.b;
                        dia diaVar = lo8Var.c;
                        do8 do8Var = lo8Var.d;
                        do8 do8Var2 = lo8Var.e;
                        int i3 = lo8Var.f;
                        pn8 pn8Var = lo8Var.g;
                        int i4 = lo8Var.h;
                        boolean z = lo8Var.i;
                        o0c o0cVar = lo8Var.j;
                        int i5 = lo8Var.k;
                        zoc zocVar = lo8Var.l;
                        gz6 gz6Var = lo8Var.m;
                        float f = lo8Var.n;
                        float f2 = lo8Var.o;
                        y00 y00Var = lo8Var.q;
                        w63 w63Var = lo8Var.r;
                        gh3 gh3Var = lo8Var.s;
                        int i6 = lo8Var.t;
                        boolean z2 = lo8Var.u;
                        boolean z3 = lo8Var.v;
                        int i7 = lo8Var.w;
                        boolean z4 = lo8Var.x;
                        boolean z5 = lo8Var.y;
                        int i8 = lo8Var.z;
                        int i9 = lo8Var.A;
                        gz6 gz6Var2 = lo8Var.B;
                        long j = lo8Var.C;
                        long j2 = lo8Var.D;
                        long j3 = lo8Var.E;
                        rac racVar = lo8Var.F;
                        oac oacVar = lo8Var.G;
                        p5f.p(o0cVar.p() || diaVar.a.b < o0cVar.o());
                        a.s = new lo8(n84Var, i2, diaVar, do8Var, do8Var2, i3, pn8Var, i4, z, zocVar, o0cVar, i5, gz6Var, f, f2, y00Var, i, w63Var, gh3Var, i6, z2, z3, i7, i8, i9, z4, z5, gz6Var2, j, j2, j3, racVar, oacVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            break;
                        } catch (RemoteException e) {
                            ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void e(bo8 bo8Var) {
        byte b = this.a;
    }

    @Override // co8
    public final void f(boolean z) {
        byte b = this.a;
    }

    @Override // co8
    public final void g(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    if (((po8) ((WeakReference) this.c).get()) != null) {
                        lo8 lo8Var = a.s;
                        n84 n84Var = lo8Var.a;
                        int i2 = lo8Var.b;
                        dia diaVar = lo8Var.c;
                        do8 do8Var = lo8Var.d;
                        do8 do8Var2 = lo8Var.e;
                        int i3 = lo8Var.f;
                        pn8 pn8Var = lo8Var.g;
                        boolean z = lo8Var.i;
                        o0c o0cVar = lo8Var.j;
                        int i4 = lo8Var.k;
                        zoc zocVar = lo8Var.l;
                        gz6 gz6Var = lo8Var.m;
                        float f = lo8Var.n;
                        float f2 = lo8Var.o;
                        int i5 = lo8Var.p;
                        y00 y00Var = lo8Var.q;
                        w63 w63Var = lo8Var.r;
                        gh3 gh3Var = lo8Var.s;
                        int i6 = lo8Var.t;
                        boolean z2 = lo8Var.u;
                        boolean z3 = lo8Var.v;
                        int i7 = lo8Var.w;
                        boolean z4 = lo8Var.x;
                        boolean z5 = lo8Var.y;
                        int i8 = lo8Var.z;
                        int i9 = lo8Var.A;
                        gz6 gz6Var2 = lo8Var.B;
                        long j = lo8Var.C;
                        long j2 = lo8Var.D;
                        long j3 = lo8Var.E;
                        rac racVar = lo8Var.F;
                        oac oacVar = lo8Var.G;
                        p5f.p(o0cVar.p() || diaVar.a.b < o0cVar.o());
                        a.s = new lo8(n84Var, i2, diaVar, do8Var, do8Var2, i3, pn8Var, i, z, zocVar, o0cVar, i4, gz6Var, f, f2, y00Var, i5, w63Var, gh3Var, i6, z2, z3, i7, i8, i9, z4, z5, gz6Var2, j, j2, j3, racVar, oacVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.r(i);
                            break;
                        } catch (RemoteException e) {
                            ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void h(boolean z) {
        byte b = this.a;
    }

    @Override // co8
    public final void i(int i) {
        byte b = this.a;
    }

    @Override // co8
    public final void l(y00 y00Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    if (((po8) ((WeakReference) this.c).get()) != null) {
                        lo8 lo8Var = a.s;
                        n84 n84Var = lo8Var.a;
                        int i = lo8Var.b;
                        dia diaVar = lo8Var.c;
                        do8 do8Var = lo8Var.d;
                        do8 do8Var2 = lo8Var.e;
                        int i2 = lo8Var.f;
                        pn8 pn8Var = lo8Var.g;
                        int i3 = lo8Var.h;
                        boolean z = lo8Var.i;
                        o0c o0cVar = lo8Var.j;
                        int i4 = lo8Var.k;
                        zoc zocVar = lo8Var.l;
                        gz6 gz6Var = lo8Var.m;
                        float f = lo8Var.n;
                        float f2 = lo8Var.o;
                        int i5 = lo8Var.p;
                        w63 w63Var = lo8Var.r;
                        gh3 gh3Var = lo8Var.s;
                        int i6 = lo8Var.t;
                        boolean z2 = lo8Var.u;
                        boolean z3 = lo8Var.v;
                        int i7 = lo8Var.w;
                        boolean z4 = lo8Var.x;
                        boolean z5 = lo8Var.y;
                        int i8 = lo8Var.z;
                        int i9 = lo8Var.A;
                        gz6 gz6Var2 = lo8Var.B;
                        long j = lo8Var.C;
                        long j2 = lo8Var.D;
                        long j3 = lo8Var.E;
                        rac racVar = lo8Var.F;
                        oac oacVar = lo8Var.G;
                        p5f.p(o0cVar.p() || diaVar.a.b < o0cVar.o());
                        a.s = new lo8(n84Var, i, diaVar, do8Var, do8Var2, i2, pn8Var, i3, z, zocVar, o0cVar, i4, gz6Var, f, f2, y00Var, i5, w63Var, gh3Var, i6, z2, z3, i7, i8, i9, z4, z5, gz6Var2, j, j2, j3, racVar, oacVar);
                        a.c.a(true, true);
                        try {
                            i47 i47Var = (i47) a.h.l.e;
                            q37 q37Var = i47Var.j;
                            q37Var.t();
                            q37Var.t.H().getClass();
                            ((y27) i47Var.p.b).a.setPlaybackToLocal(y00Var.b());
                            break;
                        } catch (RemoteException e) {
                            ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void m(oac oacVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    if (((po8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(oacVar);
                        a.c.a(true, true);
                        a.d(new jh6(oacVar, (byte) 16));
                        break;
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void o(boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    if (((po8) ((WeakReference) this.c).get()) != null) {
                        lo8 lo8Var = a.s;
                        n84 n84Var = lo8Var.a;
                        int i = lo8Var.b;
                        dia diaVar = lo8Var.c;
                        do8 do8Var = lo8Var.d;
                        do8 do8Var2 = lo8Var.e;
                        int i2 = lo8Var.f;
                        pn8 pn8Var = lo8Var.g;
                        int i3 = lo8Var.h;
                        boolean z2 = lo8Var.i;
                        o0c o0cVar = lo8Var.j;
                        int i4 = lo8Var.k;
                        zoc zocVar = lo8Var.l;
                        gz6 gz6Var = lo8Var.m;
                        float f = lo8Var.n;
                        float f2 = lo8Var.o;
                        int i5 = lo8Var.p;
                        y00 y00Var = lo8Var.q;
                        w63 w63Var = lo8Var.r;
                        gh3 gh3Var = lo8Var.s;
                        int i6 = lo8Var.t;
                        boolean z3 = lo8Var.u;
                        boolean z4 = lo8Var.v;
                        int i7 = lo8Var.w;
                        boolean z5 = lo8Var.x;
                        int i8 = lo8Var.z;
                        int i9 = lo8Var.A;
                        gz6 gz6Var2 = lo8Var.B;
                        long j = lo8Var.C;
                        long j2 = lo8Var.D;
                        long j3 = lo8Var.E;
                        rac racVar = lo8Var.F;
                        oac oacVar = lo8Var.G;
                        p5f.p(o0cVar.p() || diaVar.a.b < o0cVar.o());
                        a.s = new lo8(n84Var, i, diaVar, do8Var, do8Var2, i2, pn8Var, i3, z2, zocVar, o0cVar, i4, gz6Var, f, f2, y00Var, i5, w63Var, gh3Var, i6, z3, z4, i7, i8, i9, z5, z, gz6Var2, j, j2, j3, racVar, oacVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        break;
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    j37 j37Var = a.g.b;
                    cu5 P = j37Var.P();
                    for (int i = 0; i < P.size(); i++) {
                        p27 p27Var = (p27) P.get(i);
                        j37Var.F0();
                        a.c(p27Var, new jh6((byte) 15));
                    }
                    break;
                }
                break;
        }
    }

    @Override // co8
    public final void p(int i, boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    if (((po8) ((WeakReference) this.c).get()) != null) {
                        lo8 lo8Var = a.s;
                        a.s = lo8Var.b(i, lo8Var.z, z);
                        a.c.a(true, true);
                        try {
                            i47 i47Var = (i47) a.h.l.e;
                            q37 q37Var = i47Var.j;
                            q37Var.t();
                            i47Var.q0(q37Var.t);
                            break;
                        } catch (RemoteException e) {
                            ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void q(float f) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    lo8 lo8Var = a.s;
                    n84 n84Var = lo8Var.a;
                    int i = lo8Var.b;
                    dia diaVar = lo8Var.c;
                    do8 do8Var = lo8Var.d;
                    do8 do8Var2 = lo8Var.e;
                    int i2 = lo8Var.f;
                    pn8 pn8Var = lo8Var.g;
                    int i3 = lo8Var.h;
                    boolean z = lo8Var.i;
                    o0c o0cVar = lo8Var.j;
                    int i4 = lo8Var.k;
                    zoc zocVar = lo8Var.l;
                    gz6 gz6Var = lo8Var.m;
                    float f2 = lo8Var.n;
                    int i5 = lo8Var.p;
                    y00 y00Var = lo8Var.q;
                    w63 w63Var = lo8Var.r;
                    gh3 gh3Var = lo8Var.s;
                    int i6 = lo8Var.t;
                    boolean z2 = lo8Var.u;
                    boolean z3 = lo8Var.v;
                    int i7 = lo8Var.w;
                    boolean z4 = lo8Var.x;
                    boolean z5 = lo8Var.y;
                    int i8 = lo8Var.z;
                    int i9 = lo8Var.A;
                    gz6 gz6Var2 = lo8Var.B;
                    long j = lo8Var.C;
                    long j2 = lo8Var.D;
                    long j3 = lo8Var.E;
                    rac racVar = lo8Var.F;
                    oac oacVar = lo8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    p5f.p(o0cVar.p() || diaVar.a.b < o0cVar.o());
                    a.s = new lo8(n84Var, i, diaVar, do8Var, do8Var2, i2, pn8Var, i3, z, zocVar, o0cVar, i4, gz6Var, f, f2, y00Var, i5, w63Var, gh3Var, i6, z2, z3, i7, i8, i9, z4, z5, gz6Var2, j, j2, j3, racVar, oacVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        break;
                    } catch (RemoteException e) {
                        ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void r(int i, yy6 yy6Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    if (((po8) ((WeakReference) this.c).get()) != null) {
                        lo8 lo8Var = a.s;
                        n84 n84Var = lo8Var.a;
                        dia diaVar = lo8Var.c;
                        do8 do8Var = lo8Var.d;
                        do8 do8Var2 = lo8Var.e;
                        int i2 = lo8Var.f;
                        pn8 pn8Var = lo8Var.g;
                        int i3 = lo8Var.h;
                        boolean z = lo8Var.i;
                        o0c o0cVar = lo8Var.j;
                        int i4 = lo8Var.k;
                        zoc zocVar = lo8Var.l;
                        gz6 gz6Var = lo8Var.m;
                        float f = lo8Var.n;
                        float f2 = lo8Var.o;
                        int i5 = lo8Var.p;
                        y00 y00Var = lo8Var.q;
                        w63 w63Var = lo8Var.r;
                        gh3 gh3Var = lo8Var.s;
                        int i6 = lo8Var.t;
                        boolean z2 = lo8Var.u;
                        boolean z3 = lo8Var.v;
                        int i7 = lo8Var.w;
                        boolean z4 = lo8Var.x;
                        boolean z5 = lo8Var.y;
                        int i8 = lo8Var.z;
                        int i9 = lo8Var.A;
                        gz6 gz6Var2 = lo8Var.B;
                        long j = lo8Var.C;
                        long j2 = lo8Var.D;
                        long j3 = lo8Var.E;
                        rac racVar = lo8Var.F;
                        oac oacVar = lo8Var.G;
                        p5f.p(o0cVar.p() || diaVar.a.b < o0cVar.o());
                        a.s = new lo8(n84Var, i, diaVar, do8Var, do8Var2, i2, pn8Var, i3, z, zocVar, o0cVar, i4, gz6Var, f, f2, y00Var, i5, w63Var, gh3Var, i6, z2, z3, i7, i8, i9, z4, z5, gz6Var2, j, j2, j3, racVar, oacVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.o(yy6Var);
                            break;
                        } catch (RemoteException e) {
                            ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void t(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    po8 po8Var = (po8) ((WeakReference) this.c).get();
                    if (po8Var != null) {
                        lo8 lo8Var = a.s;
                        n84 U = po8Var.U();
                        int i2 = lo8Var.b;
                        dia diaVar = lo8Var.c;
                        do8 do8Var = lo8Var.d;
                        do8 do8Var2 = lo8Var.e;
                        int i3 = lo8Var.f;
                        pn8 pn8Var = lo8Var.g;
                        int i4 = lo8Var.h;
                        boolean z = lo8Var.i;
                        o0c o0cVar = lo8Var.j;
                        int i5 = lo8Var.k;
                        zoc zocVar = lo8Var.l;
                        gz6 gz6Var = lo8Var.m;
                        float f = lo8Var.n;
                        float f2 = lo8Var.o;
                        int i6 = lo8Var.p;
                        y00 y00Var = lo8Var.q;
                        w63 w63Var = lo8Var.r;
                        gh3 gh3Var = lo8Var.s;
                        int i7 = lo8Var.t;
                        boolean z2 = lo8Var.u;
                        boolean z3 = lo8Var.v;
                        int i8 = lo8Var.w;
                        boolean z4 = lo8Var.y;
                        int i9 = lo8Var.z;
                        gz6 gz6Var2 = lo8Var.B;
                        long j = lo8Var.C;
                        long j2 = lo8Var.D;
                        long j3 = lo8Var.E;
                        rac racVar = lo8Var.F;
                        oac oacVar = lo8Var.G;
                        boolean z5 = false;
                        if (i == 3 && z3 && i9 == 0) {
                            z5 = true;
                        }
                        p5f.p(o0cVar.p() || diaVar.a.b < o0cVar.o());
                        a.s = new lo8(U, i2, diaVar, do8Var, do8Var2, i3, pn8Var, i4, z, zocVar, o0cVar, i5, gz6Var, f, f2, y00Var, i6, w63Var, gh3Var, i7, z2, z3, i8, i9, i, z5, z4, gz6Var2, j, j2, j3, racVar, oacVar);
                        a.c.a(true, true);
                        try {
                            i80 i80Var = a.h.l;
                            po8Var.U();
                            i47 i47Var = (i47) i80Var.e;
                            q37 q37Var = i47Var.j;
                            q37Var.t();
                            i47Var.q0(q37Var.t);
                            break;
                        } catch (RemoteException e) {
                            ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void v(boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    if (((po8) ((WeakReference) this.c).get()) != null) {
                        lo8 lo8Var = a.s;
                        n84 n84Var = lo8Var.a;
                        int i = lo8Var.b;
                        dia diaVar = lo8Var.c;
                        do8 do8Var = lo8Var.d;
                        do8 do8Var2 = lo8Var.e;
                        int i2 = lo8Var.f;
                        pn8 pn8Var = lo8Var.g;
                        int i3 = lo8Var.h;
                        o0c o0cVar = lo8Var.j;
                        int i4 = lo8Var.k;
                        zoc zocVar = lo8Var.l;
                        gz6 gz6Var = lo8Var.m;
                        float f = lo8Var.n;
                        float f2 = lo8Var.o;
                        int i5 = lo8Var.p;
                        y00 y00Var = lo8Var.q;
                        w63 w63Var = lo8Var.r;
                        gh3 gh3Var = lo8Var.s;
                        int i6 = lo8Var.t;
                        boolean z2 = lo8Var.u;
                        boolean z3 = lo8Var.v;
                        int i7 = lo8Var.w;
                        boolean z4 = lo8Var.x;
                        boolean z5 = lo8Var.y;
                        int i8 = lo8Var.z;
                        int i9 = lo8Var.A;
                        gz6 gz6Var2 = lo8Var.B;
                        long j = lo8Var.C;
                        long j2 = lo8Var.D;
                        long j3 = lo8Var.E;
                        rac racVar = lo8Var.F;
                        oac oacVar = lo8Var.G;
                        p5f.p(o0cVar.p() || diaVar.a.b < o0cVar.o());
                        a.s = new lo8(n84Var, i, diaVar, do8Var, do8Var2, i2, pn8Var, i3, z, zocVar, o0cVar, i4, gz6Var, f, f2, y00Var, i5, w63Var, gh3Var, i6, z2, z3, i7, i8, i9, z4, z5, gz6Var2, j, j2, j3, racVar, oacVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.s(z);
                            break;
                        } catch (RemoteException e) {
                            ood.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void x(w63 w63Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    if (((po8) ((WeakReference) this.c).get()) != null) {
                        lo8 lo8Var = a.s;
                        n84 n84Var = lo8Var.a;
                        int i = lo8Var.b;
                        dia diaVar = lo8Var.c;
                        do8 do8Var = lo8Var.d;
                        do8 do8Var2 = lo8Var.e;
                        int i2 = lo8Var.f;
                        pn8 pn8Var = lo8Var.g;
                        int i3 = lo8Var.h;
                        boolean z = lo8Var.i;
                        o0c o0cVar = lo8Var.j;
                        int i4 = lo8Var.k;
                        zoc zocVar = lo8Var.l;
                        gz6 gz6Var = lo8Var.m;
                        float f = lo8Var.n;
                        float f2 = lo8Var.o;
                        int i5 = lo8Var.p;
                        y00 y00Var = lo8Var.q;
                        gh3 gh3Var = lo8Var.s;
                        int i6 = lo8Var.t;
                        boolean z2 = lo8Var.u;
                        boolean z3 = lo8Var.v;
                        int i7 = lo8Var.w;
                        boolean z4 = lo8Var.x;
                        boolean z5 = lo8Var.y;
                        int i8 = lo8Var.z;
                        int i9 = lo8Var.A;
                        gz6 gz6Var2 = lo8Var.B;
                        long j = lo8Var.C;
                        long j2 = lo8Var.D;
                        long j3 = lo8Var.E;
                        rac racVar = lo8Var.F;
                        oac oacVar = lo8Var.G;
                        p5f.p(o0cVar.p() || diaVar.a.b < o0cVar.o());
                        a.s = new lo8(n84Var, i, diaVar, do8Var, do8Var2, i2, pn8Var, i3, z, zocVar, o0cVar, i4, gz6Var, f, f2, y00Var, i5, w63Var, gh3Var, i6, z2, z3, i7, i8, i9, z4, z5, gz6Var2, j, j2, j3, racVar, oacVar);
                        a.c.a(true, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // co8
    public final void z(rac racVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                q37 a = a();
                if (a != null) {
                    a.t();
                    if (((po8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.a(racVar);
                        a.c.a(true, false);
                        a.d(new jh6(racVar, (byte) 14));
                        break;
                    }
                }
                break;
        }
    }

    private final void h0() {
    }

    public eu6(fu6 fu6Var, b94 b94Var) {
        this.c = fu6Var;
        this.b = b94Var;
    }

    private final void I(bo8 bo8Var) {
    }

    private final void N(boolean z) {
    }

    private final void O(boolean z) {
    }

    private final void Q(boolean z) {
    }

    private final void S(gz6 gz6Var) {
    }

    private final void T(xl7 xl7Var) {
    }

    private final void U(xl7 xl7Var) {
    }

    private final void W(pn8 pn8Var) {
    }

    private final void X(int i) {
    }

    private final void Y(int i) {
    }

    private final void Z(n84 n84Var) {
    }

    private final void a0(n84 n84Var) {
    }

    private final void b0(n84 n84Var) {
    }

    private final void e0(gz6 gz6Var) {
    }

    private final void f0(int i) {
    }

    private final void g0(int i) {
    }

    private final void i0(int i) {
    }

    private final void j(y00 y00Var) {
    }

    private final void j0(boolean z) {
    }

    private final void k(int i) {
    }

    private final void k0(boolean z) {
    }

    private final void l0(boolean z) {
    }

    private final void n(ao8 ao8Var) {
    }

    private final void o0(oac oacVar) {
    }

    private final void p0(rac racVar) {
    }

    private final void q0(zoc zocVar) {
    }

    private final void r0(float f) {
    }

    private final void s(w63 w63Var) {
    }

    private final void u(mh9 mh9Var) {
    }

    private final void w(mh9 mh9Var) {
    }

    private final void y(bo8 bo8Var) {
    }

    private final void R(int i, yy6 yy6Var) {
    }

    private final void V(int i, boolean z) {
    }

    private final void c0(int i, boolean z) {
    }

    private final void d0(int i, boolean z) {
    }

    private final void m0(int i, int i2) {
    }

    private final void n0(o0c o0cVar, int i) {
    }
}
