// default package

import android.os.RemoteException;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class su6 implements yo8 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;

    public su6(g47 g47Var, lp8 lp8Var) {
        this.b = new WeakReference(g47Var);
        this.c = new WeakReference(lp8Var);
    }

    @Override // yo8
    public final void A(int i, zo8 zo8Var, zo8 zo8Var2) {
        mcc mccVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                tu6 tu6Var = (tu6) obj;
                if (i == 1) {
                    long j = tu6Var.c;
                    if (j != -9223372036854775807L) {
                        tu6Var.c(j, zo8Var.f);
                    }
                    tu6Var.c = ((r94) this.b).k() ? zo8Var2.f : -9223372036854775807L;
                    bm.r(tu6Var.e);
                    break;
                }
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) obj).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i2 = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        lo8 lo8Var = hp8Var.g;
                        int i3 = hp8Var.h;
                        boolean z2 = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z3 = hp8Var.u;
                        boolean z4 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z5 = hp8Var.x;
                        boolean z6 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j2 = hp8Var.C;
                        long j3 = hp8Var.D;
                        long j4 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar2 = hp8Var.G;
                        try {
                            if (!l2cVar.p()) {
                                mccVar = mccVar2;
                                if (ljaVar.a.b >= l2cVar.o()) {
                                    z = false;
                                    o7f.p(z);
                                    a.s = new hp8(d94Var, i2, ljaVar, zo8Var, zo8Var2, i, lo8Var, i3, z2, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j2, j3, j4, pccVar, mccVar);
                                    a.c.a(true, true);
                                    x47 x47Var = (x47) a.h.l.e;
                                    g47 g47Var = x47Var.j;
                                    g47Var.t();
                                    x47Var.q0(g47Var.t);
                                    break;
                                }
                            } else {
                                mccVar = mccVar2;
                            }
                            x47 x47Var2 = (x47) a.h.l.e;
                            g47 g47Var2 = x47Var2.j;
                            g47Var2.t();
                            x47Var2.q0(g47Var2.t);
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        z = true;
                        o7f.p(z);
                        a.s = new hp8(d94Var, i2, ljaVar, zo8Var, zo8Var2, i, lo8Var, i3, z2, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, vz6Var2, j2, j3, j4, pccVar, mccVar);
                        a.c.a(true, true);
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void B(vz6 vz6Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i2 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i3 = hp8Var.h;
                        boolean z = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var2 = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z2 = hp8Var.u;
                        boolean z3 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z4 = hp8Var.x;
                        boolean z5 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        o7f.p(l2cVar.p() || ljaVar.a.b < l2cVar.o());
                        a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z, uqcVar, l2cVar, i4, vz6Var2, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, vz6Var, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.v();
                            break;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void C(vz6 vz6Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    hp8 hp8Var = a.s;
                    d94 d94Var = hp8Var.a;
                    int i = hp8Var.b;
                    lja ljaVar = hp8Var.c;
                    zo8 zo8Var = hp8Var.d;
                    zo8 zo8Var2 = hp8Var.e;
                    int i2 = hp8Var.f;
                    lo8 lo8Var = hp8Var.g;
                    int i3 = hp8Var.h;
                    boolean z = hp8Var.i;
                    l2c l2cVar = hp8Var.j;
                    int i4 = hp8Var.k;
                    uqc uqcVar = hp8Var.l;
                    float f = hp8Var.n;
                    float f2 = hp8Var.o;
                    int i5 = hp8Var.p;
                    y00 y00Var = hp8Var.q;
                    i73 i73Var = hp8Var.r;
                    rh3 rh3Var = hp8Var.s;
                    int i6 = hp8Var.t;
                    boolean z2 = hp8Var.u;
                    boolean z3 = hp8Var.v;
                    int i7 = hp8Var.w;
                    boolean z4 = hp8Var.x;
                    boolean z5 = hp8Var.y;
                    int i8 = hp8Var.z;
                    int i9 = hp8Var.A;
                    vz6 vz6Var2 = hp8Var.B;
                    long j = hp8Var.C;
                    long j2 = hp8Var.D;
                    long j3 = hp8Var.E;
                    pcc pccVar = hp8Var.F;
                    mcc mccVar = hp8Var.G;
                    o7f.p(l2cVar.p() || ljaVar.a.b < l2cVar.o());
                    a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, vz6Var2, j, j2, j3, pccVar, mccVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.q(vz6Var);
                        break;
                    } catch (RemoteException e) {
                        nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void D(l2c l2cVar, int i) {
        mcc mccVar;
        boolean z;
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    lp8 lp8Var = (lp8) ((WeakReference) this.c).get();
                    if (lp8Var != null) {
                        lja R0 = lp8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            hp8 hp8Var = a.s;
                            d94 d94Var = hp8Var.a;
                            int i2 = hp8Var.b;
                            lja ljaVar = hp8Var.c;
                            int i3 = hp8Var.f;
                            lo8 lo8Var = hp8Var.g;
                            int i4 = hp8Var.h;
                            boolean z2 = hp8Var.i;
                            l2c l2cVar2 = hp8Var.j;
                            int i5 = hp8Var.k;
                            uqc uqcVar = hp8Var.l;
                            vz6 vz6Var = hp8Var.m;
                            float f = hp8Var.n;
                            float f2 = hp8Var.o;
                            int i6 = hp8Var.p;
                            y00 y00Var = hp8Var.q;
                            i73 i73Var = hp8Var.r;
                            rh3 rh3Var = hp8Var.s;
                            int i7 = hp8Var.t;
                            boolean z3 = hp8Var.u;
                            boolean z4 = hp8Var.v;
                            int i8 = hp8Var.w;
                            boolean z5 = hp8Var.x;
                            boolean z6 = hp8Var.y;
                            int i9 = hp8Var.z;
                            int i10 = hp8Var.A;
                            vz6 vz6Var2 = hp8Var.B;
                            long j = hp8Var.C;
                            long j2 = hp8Var.D;
                            long j3 = hp8Var.E;
                            pcc pccVar = hp8Var.F;
                            mcc mccVar2 = hp8Var.G;
                            zo8 zo8Var = hp8Var.e;
                            zo8 zo8Var2 = R0.a;
                            if (l2cVar2.p()) {
                                mccVar = mccVar2;
                            } else {
                                mccVar = mccVar2;
                                if (ljaVar.a.b >= l2cVar2.o()) {
                                    z = false;
                                    o7f.p(z);
                                    a.s = new hp8(d94Var, i2, ljaVar, zo8Var, zo8Var2, i3, lo8Var, i4, z2, uqcVar, l2cVar2, i5, vz6Var, f, f2, y00Var, i6, i73Var, rh3Var, i7, z3, z4, i8, i9, i10, z5, z6, vz6Var2, j, j2, j3, pccVar, mccVar);
                                }
                            }
                            z = true;
                            o7f.p(z);
                            a.s = new hp8(d94Var, i2, ljaVar, zo8Var, zo8Var2, i3, lo8Var, i4, z2, uqcVar, l2cVar2, i5, vz6Var, f, f2, y00Var, i6, i73Var, rh3Var, i7, z3, z4, i8, i9, i10, z5, z6, vz6Var2, j, j2, j3, pccVar, mccVar);
                        }
                        a.s = a.s.c(l2cVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.t(l2cVar);
                            break;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void E(d94 d94Var) {
        byte b = this.a;
    }

    @Override // yo8
    public final void F(d94 d94Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        int i = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i2 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i3 = hp8Var.h;
                        boolean z = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z2 = hp8Var.u;
                        boolean z3 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z4 = hp8Var.x;
                        boolean z5 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        o7f.p(l2cVar.p() || ljaVar.a.b < l2cVar.o());
                        a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            x47 x47Var = (x47) a.h.l.e;
                            g47 g47Var = x47Var.j;
                            g47Var.t();
                            x47Var.q0(g47Var.t);
                            break;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void G(li9 li9Var) {
        byte b = this.a;
    }

    @Override // yo8
    public final void H(int i, boolean z) {
        byte b = this.a;
    }

    @Override // yo8
    public final void J(lo8 lo8Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i2 = hp8Var.f;
                        int i3 = hp8Var.h;
                        boolean z = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z2 = hp8Var.u;
                        boolean z3 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z4 = hp8Var.x;
                        boolean z5 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        o7f.p(l2cVar.p() || ljaVar.a.b < l2cVar.o());
                        a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            x47 x47Var = (x47) a.h.l.e;
                            g47 g47Var = x47Var.j;
                            g47Var.t();
                            x47Var.q0(g47Var.t);
                            break;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void K(wo8 wo8Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        a.f(wo8Var);
                        break;
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void L(nm7 nm7Var) {
        byte b = this.a;
    }

    @Override // yo8
    public final void M(int i, int i2) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        a.d(new vm0(i, i2, (byte) 3));
                        break;
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void P(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                r94 r94Var = (r94) this.b;
                tu6 tu6Var = (tu6) obj;
                g76 g76Var = tu6Var.e;
                if (z) {
                    tu6Var.c = r94Var.n();
                } else {
                    long n = r94Var.n();
                    long j = tu6Var.c;
                    if (j != -9223372036854775807L && n > j) {
                        tu6Var.c(j, n);
                    }
                    tu6Var.c = -9223372036854775807L;
                }
                bm.r(g76Var);
                if (!z) {
                    bm.g3(g76Var, 60000L);
                    break;
                }
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) obj).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i2 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i3 = hp8Var.h;
                        boolean z2 = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z3 = hp8Var.u;
                        boolean z4 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z5 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j2 = hp8Var.C;
                        long j3 = hp8Var.D;
                        long j4 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        o7f.p(l2cVar.p() || ljaVar.a.b < l2cVar.o());
                        a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z2, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z, z5, vz6Var2, j2, j3, j4, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            x47 x47Var = (x47) a.h.l.e;
                            g47 g47Var = x47Var.j;
                            g47Var.t();
                            x47Var.q0(g47Var.t);
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        break;
                    }
                }
                break;
        }
    }

    public final g47 a() {
        return (g47) ((WeakReference) this.b).get();
    }

    @Override // yo8
    public final void b(uqc uqcVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    hp8 hp8Var = a.s;
                    d94 d94Var = hp8Var.a;
                    int i = hp8Var.b;
                    lja ljaVar = hp8Var.c;
                    zo8 zo8Var = hp8Var.d;
                    zo8 zo8Var2 = hp8Var.e;
                    int i2 = hp8Var.f;
                    lo8 lo8Var = hp8Var.g;
                    int i3 = hp8Var.h;
                    boolean z = hp8Var.i;
                    l2c l2cVar = hp8Var.j;
                    int i4 = hp8Var.k;
                    vz6 vz6Var = hp8Var.m;
                    float f = hp8Var.n;
                    float f2 = hp8Var.o;
                    int i5 = hp8Var.p;
                    y00 y00Var = hp8Var.q;
                    i73 i73Var = hp8Var.r;
                    rh3 rh3Var = hp8Var.s;
                    int i6 = hp8Var.t;
                    boolean z2 = hp8Var.u;
                    boolean z3 = hp8Var.v;
                    int i7 = hp8Var.w;
                    boolean z4 = hp8Var.x;
                    boolean z5 = hp8Var.y;
                    int i8 = hp8Var.z;
                    int i9 = hp8Var.A;
                    vz6 vz6Var2 = hp8Var.B;
                    long j = hp8Var.C;
                    long j2 = hp8Var.D;
                    long j3 = hp8Var.E;
                    pcc pccVar = hp8Var.F;
                    mcc mccVar = hp8Var.G;
                    o7f.p(l2cVar.p() || ljaVar.a.b < l2cVar.o());
                    a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, vz6Var2, j, j2, j3, pccVar, mccVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        break;
                    } catch (RemoteException e) {
                        nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void c(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        a.s = hp8Var.b(hp8Var.w, i, hp8Var.v);
                        a.c.a(true, true);
                        try {
                            x47 x47Var = (x47) a.h.l.e;
                            g47 g47Var = x47Var.j;
                            g47Var.t();
                            x47Var.q0(g47Var.t);
                            break;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void d(xo8 xo8Var) {
        byte b = this.a;
    }

    @Override // yo8
    public final void e(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i2 = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i3 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i4 = hp8Var.h;
                        boolean z = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i5 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z2 = hp8Var.u;
                        boolean z3 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z4 = hp8Var.x;
                        boolean z5 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        o7f.p(l2cVar.p() || ljaVar.a.b < l2cVar.o());
                        a.s = new hp8(d94Var, i2, ljaVar, zo8Var, zo8Var2, i3, lo8Var, i4, z, uqcVar, l2cVar, i5, vz6Var, f, f2, y00Var, i, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            break;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void f(boolean z) {
        byte b = this.a;
    }

    @Override // yo8
    public final void g(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i2 = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i3 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        boolean z = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z2 = hp8Var.u;
                        boolean z3 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z4 = hp8Var.x;
                        boolean z5 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        o7f.p(l2cVar.p() || ljaVar.a.b < l2cVar.o());
                        a.s = new hp8(d94Var, i2, ljaVar, zo8Var, zo8Var2, i3, lo8Var, i, z, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.r(i);
                            break;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void h(int i) {
        byte b = this.a;
    }

    @Override // yo8
    public final void j(boolean z) {
        byte b = this.a;
    }

    @Override // yo8
    public final void l(y00 y00Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i2 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i3 = hp8Var.h;
                        boolean z = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z2 = hp8Var.u;
                        boolean z3 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z4 = hp8Var.x;
                        boolean z5 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        o7f.p(l2cVar.p() || ljaVar.a.b < l2cVar.o());
                        a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            x47 x47Var = (x47) a.h.l.e;
                            g47 g47Var = x47Var.j;
                            g47Var.t();
                            g47Var.t.H().getClass();
                            ((n37) x47Var.p.b).a.setPlaybackToLocal(y00Var.b());
                            break;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void m(mcc mccVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(mccVar);
                        a.c.a(true, true);
                        a.d(new ji6(mccVar, (byte) 17));
                        break;
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void o(boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i2 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i3 = hp8Var.h;
                        boolean z2 = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z3 = hp8Var.u;
                        boolean z4 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z5 = hp8Var.x;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        o7f.p(l2cVar.p() || ljaVar.a.b < l2cVar.o());
                        a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z2, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        break;
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    y37 y37Var = a.g.b;
                    bv5 L = y37Var.L();
                    for (int i = 0; i < L.size(); i++) {
                        d37 d37Var = (d37) L.get(i);
                        y37Var.y0();
                        a.c(d37Var, new ji6((byte) 16));
                    }
                    break;
                }
                break;
        }
    }

    @Override // yo8
    public final void p(int i, boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        a.s = hp8Var.b(i, hp8Var.z, z);
                        a.c.a(true, true);
                        try {
                            x47 x47Var = (x47) a.h.l.e;
                            g47 g47Var = x47Var.j;
                            g47Var.t();
                            x47Var.q0(g47Var.t);
                            break;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void q(float f) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    hp8 hp8Var = a.s;
                    d94 d94Var = hp8Var.a;
                    int i = hp8Var.b;
                    lja ljaVar = hp8Var.c;
                    zo8 zo8Var = hp8Var.d;
                    zo8 zo8Var2 = hp8Var.e;
                    int i2 = hp8Var.f;
                    lo8 lo8Var = hp8Var.g;
                    int i3 = hp8Var.h;
                    boolean z = hp8Var.i;
                    l2c l2cVar = hp8Var.j;
                    int i4 = hp8Var.k;
                    uqc uqcVar = hp8Var.l;
                    vz6 vz6Var = hp8Var.m;
                    float f2 = hp8Var.n;
                    int i5 = hp8Var.p;
                    y00 y00Var = hp8Var.q;
                    i73 i73Var = hp8Var.r;
                    rh3 rh3Var = hp8Var.s;
                    int i6 = hp8Var.t;
                    boolean z2 = hp8Var.u;
                    boolean z3 = hp8Var.v;
                    int i7 = hp8Var.w;
                    boolean z4 = hp8Var.x;
                    boolean z5 = hp8Var.y;
                    int i8 = hp8Var.z;
                    int i9 = hp8Var.A;
                    vz6 vz6Var2 = hp8Var.B;
                    long j = hp8Var.C;
                    long j2 = hp8Var.D;
                    long j3 = hp8Var.E;
                    pcc pccVar = hp8Var.F;
                    mcc mccVar = hp8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    o7f.p(l2cVar.p() || ljaVar.a.b < l2cVar.o());
                    a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, vz6Var2, j, j2, j3, pccVar, mccVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        break;
                    } catch (RemoteException e) {
                        nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void r(int i, nz6 nz6Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i2 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i3 = hp8Var.h;
                        boolean z = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z2 = hp8Var.u;
                        boolean z3 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z4 = hp8Var.x;
                        boolean z5 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        o7f.p(l2cVar.p() || ljaVar.a.b < l2cVar.o());
                        a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.o(nz6Var);
                            break;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void t(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    lp8 lp8Var = (lp8) ((WeakReference) this.c).get();
                    if (lp8Var != null) {
                        hp8 hp8Var = a.s;
                        d94 U = lp8Var.U();
                        int i2 = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i3 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i4 = hp8Var.h;
                        boolean z = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i5 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i6 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i7 = hp8Var.t;
                        boolean z2 = hp8Var.u;
                        boolean z3 = hp8Var.v;
                        int i8 = hp8Var.w;
                        boolean z4 = hp8Var.y;
                        int i9 = hp8Var.z;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        boolean z5 = false;
                        if (i == 3 && z3 && i9 == 0) {
                            z5 = true;
                        }
                        o7f.p(l2cVar.p() || ljaVar.a.b < l2cVar.o());
                        a.s = new hp8(U, i2, ljaVar, zo8Var, zo8Var2, i3, lo8Var, i4, z, uqcVar, l2cVar, i5, vz6Var, f, f2, y00Var, i6, i73Var, rh3Var, i7, z2, z3, i8, i9, i, z5, z4, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            j80 j80Var = a.h.l;
                            lp8Var.U();
                            x47 x47Var = (x47) j80Var.e;
                            g47 g47Var = x47Var.j;
                            g47Var.t();
                            x47Var.q0(g47Var.t);
                            break;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void v(boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i2 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i3 = hp8Var.h;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        i73 i73Var = hp8Var.r;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z2 = hp8Var.u;
                        boolean z3 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z4 = hp8Var.x;
                        boolean z5 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        o7f.p(l2cVar.p() || ljaVar.a.b < l2cVar.o());
                        a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.s(z);
                            break;
                        } catch (RemoteException e) {
                            nqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void x(i73 i73Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        hp8 hp8Var = a.s;
                        d94 d94Var = hp8Var.a;
                        int i = hp8Var.b;
                        lja ljaVar = hp8Var.c;
                        zo8 zo8Var = hp8Var.d;
                        zo8 zo8Var2 = hp8Var.e;
                        int i2 = hp8Var.f;
                        lo8 lo8Var = hp8Var.g;
                        int i3 = hp8Var.h;
                        boolean z = hp8Var.i;
                        l2c l2cVar = hp8Var.j;
                        int i4 = hp8Var.k;
                        uqc uqcVar = hp8Var.l;
                        vz6 vz6Var = hp8Var.m;
                        float f = hp8Var.n;
                        float f2 = hp8Var.o;
                        int i5 = hp8Var.p;
                        y00 y00Var = hp8Var.q;
                        rh3 rh3Var = hp8Var.s;
                        int i6 = hp8Var.t;
                        boolean z2 = hp8Var.u;
                        boolean z3 = hp8Var.v;
                        int i7 = hp8Var.w;
                        boolean z4 = hp8Var.x;
                        boolean z5 = hp8Var.y;
                        int i8 = hp8Var.z;
                        int i9 = hp8Var.A;
                        vz6 vz6Var2 = hp8Var.B;
                        long j = hp8Var.C;
                        long j2 = hp8Var.D;
                        long j3 = hp8Var.E;
                        pcc pccVar = hp8Var.F;
                        mcc mccVar = hp8Var.G;
                        o7f.p(l2cVar.p() || ljaVar.a.b < l2cVar.o());
                        a.s = new hp8(d94Var, i, ljaVar, zo8Var, zo8Var2, i2, lo8Var, i3, z, uqcVar, l2cVar, i4, vz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, vz6Var2, j, j2, j3, pccVar, mccVar);
                        a.c.a(true, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // yo8
    public final void z(pcc pccVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                g47 a = a();
                if (a != null) {
                    a.t();
                    if (((lp8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.a(pccVar);
                        a.c.a(true, false);
                        a.d(new ji6(pccVar, (byte) 15));
                        break;
                    }
                }
                break;
        }
    }

    private final void h0() {
    }

    public su6(tu6 tu6Var, r94 r94Var) {
        this.c = tu6Var;
        this.b = r94Var;
    }

    private final void I(xo8 xo8Var) {
    }

    private final void N(boolean z) {
    }

    private final void O(boolean z) {
    }

    private final void Q(boolean z) {
    }

    private final void S(vz6 vz6Var) {
    }

    private final void T(nm7 nm7Var) {
    }

    private final void U(nm7 nm7Var) {
    }

    private final void W(lo8 lo8Var) {
    }

    private final void X(int i) {
    }

    private final void Y(int i) {
    }

    private final void Z(d94 d94Var) {
    }

    private final void a0(d94 d94Var) {
    }

    private final void b0(d94 d94Var) {
    }

    private final void e0(vz6 vz6Var) {
    }

    private final void f0(int i) {
    }

    private final void g0(int i) {
    }

    private final void i(y00 y00Var) {
    }

    private final void i0(int i) {
    }

    private final void j0(boolean z) {
    }

    private final void k(int i) {
    }

    private final void k0(boolean z) {
    }

    private final void l0(boolean z) {
    }

    private final void n(wo8 wo8Var) {
    }

    private final void o0(mcc mccVar) {
    }

    private final void p0(pcc pccVar) {
    }

    private final void q0(uqc uqcVar) {
    }

    private final void r0(float f) {
    }

    private final void s(i73 i73Var) {
    }

    private final void u(li9 li9Var) {
    }

    private final void w(li9 li9Var) {
    }

    private final void y(xo8 xo8Var) {
    }

    private final void R(int i, nz6 nz6Var) {
    }

    private final void V(int i, boolean z) {
    }

    private final void c0(int i, boolean z) {
    }

    private final void d0(int i, boolean z) {
    }

    private final void m0(int i, int i2) {
    }

    private final void n0(l2c l2cVar, int i) {
    }
}
