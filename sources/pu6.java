// default package

import android.os.RemoteException;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class pu6 implements vo8 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;

    public pu6(d47 d47Var, ip8 ip8Var) {
        this.b = new WeakReference(d47Var);
        this.c = new WeakReference(ip8Var);
    }

    @Override // vo8
    public final void A(int i, wo8 wo8Var, wo8 wo8Var2) {
        icc iccVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                qu6 qu6Var = (qu6) obj;
                if (i == 1) {
                    long j = qu6Var.c;
                    if (j != -9223372036854775807L) {
                        qu6Var.c(j, wo8Var.f);
                    }
                    qu6Var.c = ((q94) this.b).k() ? wo8Var2.f : -9223372036854775807L;
                    bm.r(qu6Var.e);
                    break;
                }
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ip8) ((WeakReference) obj).get()) != null) {
                        ep8 ep8Var = a.s;
                        c94 c94Var = ep8Var.a;
                        int i2 = ep8Var.b;
                        ija ijaVar = ep8Var.c;
                        io8 io8Var = ep8Var.g;
                        int i3 = ep8Var.h;
                        boolean z2 = ep8Var.i;
                        h2c h2cVar = ep8Var.j;
                        int i4 = ep8Var.k;
                        qqc qqcVar = ep8Var.l;
                        sz6 sz6Var = ep8Var.m;
                        float f = ep8Var.n;
                        float f2 = ep8Var.o;
                        int i5 = ep8Var.p;
                        y00 y00Var = ep8Var.q;
                        i73 i73Var = ep8Var.r;
                        rh3 rh3Var = ep8Var.s;
                        int i6 = ep8Var.t;
                        boolean z3 = ep8Var.u;
                        boolean z4 = ep8Var.v;
                        int i7 = ep8Var.w;
                        boolean z5 = ep8Var.x;
                        boolean z6 = ep8Var.y;
                        int i8 = ep8Var.z;
                        int i9 = ep8Var.A;
                        sz6 sz6Var2 = ep8Var.B;
                        long j2 = ep8Var.C;
                        long j3 = ep8Var.D;
                        long j4 = ep8Var.E;
                        lcc lccVar = ep8Var.F;
                        icc iccVar2 = ep8Var.G;
                        try {
                            if (!h2cVar.p()) {
                                iccVar = iccVar2;
                                if (ijaVar.a.b >= h2cVar.o()) {
                                    z = false;
                                    k7f.p(z);
                                    a.s = new ep8(c94Var, i2, ijaVar, wo8Var, wo8Var2, i, io8Var, i3, z2, qqcVar, h2cVar, i4, sz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, sz6Var2, j2, j3, j4, lccVar, iccVar);
                                    a.c.a(true, true);
                                    u47 u47Var = (u47) a.h.l.e;
                                    d47 d47Var = u47Var.j;
                                    d47Var.t();
                                    u47Var.q0(d47Var.t);
                                    break;
                                }
                            } else {
                                iccVar = iccVar2;
                            }
                            u47 u47Var2 = (u47) a.h.l.e;
                            d47 d47Var2 = u47Var2.j;
                            d47Var2.t();
                            u47Var2.q0(d47Var2.t);
                        } catch (RemoteException e) {
                            jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        z = true;
                        k7f.p(z);
                        a.s = new ep8(c94Var, i2, ijaVar, wo8Var, wo8Var2, i, io8Var, i3, z2, qqcVar, h2cVar, i4, sz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, sz6Var2, j2, j3, j4, lccVar, iccVar);
                        a.c.a(true, true);
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void B(sz6 sz6Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ip8) ((WeakReference) this.c).get()) != null) {
                        ep8 ep8Var = a.s;
                        c94 c94Var = ep8Var.a;
                        int i = ep8Var.b;
                        ija ijaVar = ep8Var.c;
                        wo8 wo8Var = ep8Var.d;
                        wo8 wo8Var2 = ep8Var.e;
                        int i2 = ep8Var.f;
                        io8 io8Var = ep8Var.g;
                        int i3 = ep8Var.h;
                        boolean z = ep8Var.i;
                        h2c h2cVar = ep8Var.j;
                        int i4 = ep8Var.k;
                        qqc qqcVar = ep8Var.l;
                        sz6 sz6Var2 = ep8Var.m;
                        float f = ep8Var.n;
                        float f2 = ep8Var.o;
                        int i5 = ep8Var.p;
                        y00 y00Var = ep8Var.q;
                        i73 i73Var = ep8Var.r;
                        rh3 rh3Var = ep8Var.s;
                        int i6 = ep8Var.t;
                        boolean z2 = ep8Var.u;
                        boolean z3 = ep8Var.v;
                        int i7 = ep8Var.w;
                        boolean z4 = ep8Var.x;
                        boolean z5 = ep8Var.y;
                        int i8 = ep8Var.z;
                        int i9 = ep8Var.A;
                        long j = ep8Var.C;
                        long j2 = ep8Var.D;
                        long j3 = ep8Var.E;
                        lcc lccVar = ep8Var.F;
                        icc iccVar = ep8Var.G;
                        k7f.p(h2cVar.p() || ijaVar.a.b < h2cVar.o());
                        a.s = new ep8(c94Var, i, ijaVar, wo8Var, wo8Var2, i2, io8Var, i3, z, qqcVar, h2cVar, i4, sz6Var2, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, sz6Var, j, j2, j3, lccVar, iccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.v();
                            break;
                        } catch (RemoteException e) {
                            jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void C(sz6 sz6Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    ep8 ep8Var = a.s;
                    c94 c94Var = ep8Var.a;
                    int i = ep8Var.b;
                    ija ijaVar = ep8Var.c;
                    wo8 wo8Var = ep8Var.d;
                    wo8 wo8Var2 = ep8Var.e;
                    int i2 = ep8Var.f;
                    io8 io8Var = ep8Var.g;
                    int i3 = ep8Var.h;
                    boolean z = ep8Var.i;
                    h2c h2cVar = ep8Var.j;
                    int i4 = ep8Var.k;
                    qqc qqcVar = ep8Var.l;
                    float f = ep8Var.n;
                    float f2 = ep8Var.o;
                    int i5 = ep8Var.p;
                    y00 y00Var = ep8Var.q;
                    i73 i73Var = ep8Var.r;
                    rh3 rh3Var = ep8Var.s;
                    int i6 = ep8Var.t;
                    boolean z2 = ep8Var.u;
                    boolean z3 = ep8Var.v;
                    int i7 = ep8Var.w;
                    boolean z4 = ep8Var.x;
                    boolean z5 = ep8Var.y;
                    int i8 = ep8Var.z;
                    int i9 = ep8Var.A;
                    sz6 sz6Var2 = ep8Var.B;
                    long j = ep8Var.C;
                    long j2 = ep8Var.D;
                    long j3 = ep8Var.E;
                    lcc lccVar = ep8Var.F;
                    icc iccVar = ep8Var.G;
                    k7f.p(h2cVar.p() || ijaVar.a.b < h2cVar.o());
                    a.s = new ep8(c94Var, i, ijaVar, wo8Var, wo8Var2, i2, io8Var, i3, z, qqcVar, h2cVar, i4, sz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, sz6Var2, j, j2, j3, lccVar, iccVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.q(sz6Var);
                        break;
                    } catch (RemoteException e) {
                        jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void D(h2c h2cVar, int i) {
        icc iccVar;
        boolean z;
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    ip8 ip8Var = (ip8) ((WeakReference) this.c).get();
                    if (ip8Var != null) {
                        ija R0 = ip8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            ep8 ep8Var = a.s;
                            c94 c94Var = ep8Var.a;
                            int i2 = ep8Var.b;
                            ija ijaVar = ep8Var.c;
                            int i3 = ep8Var.f;
                            io8 io8Var = ep8Var.g;
                            int i4 = ep8Var.h;
                            boolean z2 = ep8Var.i;
                            h2c h2cVar2 = ep8Var.j;
                            int i5 = ep8Var.k;
                            qqc qqcVar = ep8Var.l;
                            sz6 sz6Var = ep8Var.m;
                            float f = ep8Var.n;
                            float f2 = ep8Var.o;
                            int i6 = ep8Var.p;
                            y00 y00Var = ep8Var.q;
                            i73 i73Var = ep8Var.r;
                            rh3 rh3Var = ep8Var.s;
                            int i7 = ep8Var.t;
                            boolean z3 = ep8Var.u;
                            boolean z4 = ep8Var.v;
                            int i8 = ep8Var.w;
                            boolean z5 = ep8Var.x;
                            boolean z6 = ep8Var.y;
                            int i9 = ep8Var.z;
                            int i10 = ep8Var.A;
                            sz6 sz6Var2 = ep8Var.B;
                            long j = ep8Var.C;
                            long j2 = ep8Var.D;
                            long j3 = ep8Var.E;
                            lcc lccVar = ep8Var.F;
                            icc iccVar2 = ep8Var.G;
                            wo8 wo8Var = ep8Var.e;
                            wo8 wo8Var2 = R0.a;
                            if (h2cVar2.p()) {
                                iccVar = iccVar2;
                            } else {
                                iccVar = iccVar2;
                                if (ijaVar.a.b >= h2cVar2.o()) {
                                    z = false;
                                    k7f.p(z);
                                    a.s = new ep8(c94Var, i2, ijaVar, wo8Var, wo8Var2, i3, io8Var, i4, z2, qqcVar, h2cVar2, i5, sz6Var, f, f2, y00Var, i6, i73Var, rh3Var, i7, z3, z4, i8, i9, i10, z5, z6, sz6Var2, j, j2, j3, lccVar, iccVar);
                                }
                            }
                            z = true;
                            k7f.p(z);
                            a.s = new ep8(c94Var, i2, ijaVar, wo8Var, wo8Var2, i3, io8Var, i4, z2, qqcVar, h2cVar2, i5, sz6Var, f, f2, y00Var, i6, i73Var, rh3Var, i7, z3, z4, i8, i9, i10, z5, z6, sz6Var2, j, j2, j3, lccVar, iccVar);
                        }
                        a.s = a.s.c(h2cVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.t(h2cVar);
                            break;
                        } catch (RemoteException e) {
                            jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void E(c94 c94Var) {
        byte b = this.a;
    }

    @Override // vo8
    public final void F(c94 c94Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ip8) ((WeakReference) this.c).get()) != null) {
                        ep8 ep8Var = a.s;
                        int i = ep8Var.b;
                        ija ijaVar = ep8Var.c;
                        wo8 wo8Var = ep8Var.d;
                        wo8 wo8Var2 = ep8Var.e;
                        int i2 = ep8Var.f;
                        io8 io8Var = ep8Var.g;
                        int i3 = ep8Var.h;
                        boolean z = ep8Var.i;
                        h2c h2cVar = ep8Var.j;
                        int i4 = ep8Var.k;
                        qqc qqcVar = ep8Var.l;
                        sz6 sz6Var = ep8Var.m;
                        float f = ep8Var.n;
                        float f2 = ep8Var.o;
                        int i5 = ep8Var.p;
                        y00 y00Var = ep8Var.q;
                        i73 i73Var = ep8Var.r;
                        rh3 rh3Var = ep8Var.s;
                        int i6 = ep8Var.t;
                        boolean z2 = ep8Var.u;
                        boolean z3 = ep8Var.v;
                        int i7 = ep8Var.w;
                        boolean z4 = ep8Var.x;
                        boolean z5 = ep8Var.y;
                        int i8 = ep8Var.z;
                        int i9 = ep8Var.A;
                        sz6 sz6Var2 = ep8Var.B;
                        long j = ep8Var.C;
                        long j2 = ep8Var.D;
                        long j3 = ep8Var.E;
                        lcc lccVar = ep8Var.F;
                        icc iccVar = ep8Var.G;
                        k7f.p(h2cVar.p() || ijaVar.a.b < h2cVar.o());
                        a.s = new ep8(c94Var, i, ijaVar, wo8Var, wo8Var2, i2, io8Var, i3, z, qqcVar, h2cVar, i4, sz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, sz6Var2, j, j2, j3, lccVar, iccVar);
                        a.c.a(true, true);
                        try {
                            u47 u47Var = (u47) a.h.l.e;
                            d47 d47Var = u47Var.j;
                            d47Var.t();
                            u47Var.q0(d47Var.t);
                            break;
                        } catch (RemoteException e) {
                            jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void G(ii9 ii9Var) {
        byte b = this.a;
    }

    @Override // vo8
    public final void H(int i, boolean z) {
        byte b = this.a;
    }

    @Override // vo8
    public final void J(io8 io8Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ip8) ((WeakReference) this.c).get()) != null) {
                        ep8 ep8Var = a.s;
                        c94 c94Var = ep8Var.a;
                        int i = ep8Var.b;
                        ija ijaVar = ep8Var.c;
                        wo8 wo8Var = ep8Var.d;
                        wo8 wo8Var2 = ep8Var.e;
                        int i2 = ep8Var.f;
                        int i3 = ep8Var.h;
                        boolean z = ep8Var.i;
                        h2c h2cVar = ep8Var.j;
                        int i4 = ep8Var.k;
                        qqc qqcVar = ep8Var.l;
                        sz6 sz6Var = ep8Var.m;
                        float f = ep8Var.n;
                        float f2 = ep8Var.o;
                        int i5 = ep8Var.p;
                        y00 y00Var = ep8Var.q;
                        i73 i73Var = ep8Var.r;
                        rh3 rh3Var = ep8Var.s;
                        int i6 = ep8Var.t;
                        boolean z2 = ep8Var.u;
                        boolean z3 = ep8Var.v;
                        int i7 = ep8Var.w;
                        boolean z4 = ep8Var.x;
                        boolean z5 = ep8Var.y;
                        int i8 = ep8Var.z;
                        int i9 = ep8Var.A;
                        sz6 sz6Var2 = ep8Var.B;
                        long j = ep8Var.C;
                        long j2 = ep8Var.D;
                        long j3 = ep8Var.E;
                        lcc lccVar = ep8Var.F;
                        icc iccVar = ep8Var.G;
                        k7f.p(h2cVar.p() || ijaVar.a.b < h2cVar.o());
                        a.s = new ep8(c94Var, i, ijaVar, wo8Var, wo8Var2, i2, io8Var, i3, z, qqcVar, h2cVar, i4, sz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, sz6Var2, j, j2, j3, lccVar, iccVar);
                        a.c.a(true, true);
                        try {
                            u47 u47Var = (u47) a.h.l.e;
                            d47 d47Var = u47Var.j;
                            d47Var.t();
                            u47Var.q0(d47Var.t);
                            break;
                        } catch (RemoteException e) {
                            jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void K(to8 to8Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ip8) ((WeakReference) this.c).get()) != null) {
                        a.f(to8Var);
                        break;
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void L(km7 km7Var) {
        byte b = this.a;
    }

    @Override // vo8
    public final void M(int i, int i2) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ip8) ((WeakReference) this.c).get()) != null) {
                        a.d(new vm0(i, i2, (byte) 3));
                        break;
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void P(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                q94 q94Var = (q94) this.b;
                qu6 qu6Var = (qu6) obj;
                f86 f86Var = qu6Var.e;
                if (z) {
                    qu6Var.c = q94Var.n();
                } else {
                    long n = q94Var.n();
                    long j = qu6Var.c;
                    if (j != -9223372036854775807L && n > j) {
                        qu6Var.c(j, n);
                    }
                    qu6Var.c = -9223372036854775807L;
                }
                bm.r(f86Var);
                if (!z) {
                    bm.g3(f86Var, 60000L);
                    break;
                }
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ip8) ((WeakReference) obj).get()) != null) {
                        ep8 ep8Var = a.s;
                        c94 c94Var = ep8Var.a;
                        int i = ep8Var.b;
                        ija ijaVar = ep8Var.c;
                        wo8 wo8Var = ep8Var.d;
                        wo8 wo8Var2 = ep8Var.e;
                        int i2 = ep8Var.f;
                        io8 io8Var = ep8Var.g;
                        int i3 = ep8Var.h;
                        boolean z2 = ep8Var.i;
                        h2c h2cVar = ep8Var.j;
                        int i4 = ep8Var.k;
                        qqc qqcVar = ep8Var.l;
                        sz6 sz6Var = ep8Var.m;
                        float f = ep8Var.n;
                        float f2 = ep8Var.o;
                        int i5 = ep8Var.p;
                        y00 y00Var = ep8Var.q;
                        i73 i73Var = ep8Var.r;
                        rh3 rh3Var = ep8Var.s;
                        int i6 = ep8Var.t;
                        boolean z3 = ep8Var.u;
                        boolean z4 = ep8Var.v;
                        int i7 = ep8Var.w;
                        boolean z5 = ep8Var.y;
                        int i8 = ep8Var.z;
                        int i9 = ep8Var.A;
                        sz6 sz6Var2 = ep8Var.B;
                        long j2 = ep8Var.C;
                        long j3 = ep8Var.D;
                        long j4 = ep8Var.E;
                        lcc lccVar = ep8Var.F;
                        icc iccVar = ep8Var.G;
                        k7f.p(h2cVar.p() || ijaVar.a.b < h2cVar.o());
                        a.s = new ep8(c94Var, i, ijaVar, wo8Var, wo8Var2, i2, io8Var, i3, z2, qqcVar, h2cVar, i4, sz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z, z5, sz6Var2, j2, j3, j4, lccVar, iccVar);
                        a.c.a(true, true);
                        try {
                            u47 u47Var = (u47) a.h.l.e;
                            d47 d47Var = u47Var.j;
                            d47Var.t();
                            u47Var.q0(d47Var.t);
                        } catch (RemoteException e) {
                            jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        break;
                    }
                }
                break;
        }
    }

    public final d47 a() {
        return (d47) ((WeakReference) this.b).get();
    }

    @Override // vo8
    public final void b(qqc qqcVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    ep8 ep8Var = a.s;
                    c94 c94Var = ep8Var.a;
                    int i = ep8Var.b;
                    ija ijaVar = ep8Var.c;
                    wo8 wo8Var = ep8Var.d;
                    wo8 wo8Var2 = ep8Var.e;
                    int i2 = ep8Var.f;
                    io8 io8Var = ep8Var.g;
                    int i3 = ep8Var.h;
                    boolean z = ep8Var.i;
                    h2c h2cVar = ep8Var.j;
                    int i4 = ep8Var.k;
                    sz6 sz6Var = ep8Var.m;
                    float f = ep8Var.n;
                    float f2 = ep8Var.o;
                    int i5 = ep8Var.p;
                    y00 y00Var = ep8Var.q;
                    i73 i73Var = ep8Var.r;
                    rh3 rh3Var = ep8Var.s;
                    int i6 = ep8Var.t;
                    boolean z2 = ep8Var.u;
                    boolean z3 = ep8Var.v;
                    int i7 = ep8Var.w;
                    boolean z4 = ep8Var.x;
                    boolean z5 = ep8Var.y;
                    int i8 = ep8Var.z;
                    int i9 = ep8Var.A;
                    sz6 sz6Var2 = ep8Var.B;
                    long j = ep8Var.C;
                    long j2 = ep8Var.D;
                    long j3 = ep8Var.E;
                    lcc lccVar = ep8Var.F;
                    icc iccVar = ep8Var.G;
                    k7f.p(h2cVar.p() || ijaVar.a.b < h2cVar.o());
                    a.s = new ep8(c94Var, i, ijaVar, wo8Var, wo8Var2, i2, io8Var, i3, z, qqcVar, h2cVar, i4, sz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, sz6Var2, j, j2, j3, lccVar, iccVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        break;
                    } catch (RemoteException e) {
                        jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void c(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ip8) ((WeakReference) this.c).get()) != null) {
                        ep8 ep8Var = a.s;
                        a.s = ep8Var.b(ep8Var.w, i, ep8Var.v);
                        a.c.a(true, true);
                        try {
                            u47 u47Var = (u47) a.h.l.e;
                            d47 d47Var = u47Var.j;
                            d47Var.t();
                            u47Var.q0(d47Var.t);
                            break;
                        } catch (RemoteException e) {
                            jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void d(uo8 uo8Var) {
        byte b = this.a;
    }

    @Override // vo8
    public final void e(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ip8) ((WeakReference) this.c).get()) != null) {
                        ep8 ep8Var = a.s;
                        c94 c94Var = ep8Var.a;
                        int i2 = ep8Var.b;
                        ija ijaVar = ep8Var.c;
                        wo8 wo8Var = ep8Var.d;
                        wo8 wo8Var2 = ep8Var.e;
                        int i3 = ep8Var.f;
                        io8 io8Var = ep8Var.g;
                        int i4 = ep8Var.h;
                        boolean z = ep8Var.i;
                        h2c h2cVar = ep8Var.j;
                        int i5 = ep8Var.k;
                        qqc qqcVar = ep8Var.l;
                        sz6 sz6Var = ep8Var.m;
                        float f = ep8Var.n;
                        float f2 = ep8Var.o;
                        y00 y00Var = ep8Var.q;
                        i73 i73Var = ep8Var.r;
                        rh3 rh3Var = ep8Var.s;
                        int i6 = ep8Var.t;
                        boolean z2 = ep8Var.u;
                        boolean z3 = ep8Var.v;
                        int i7 = ep8Var.w;
                        boolean z4 = ep8Var.x;
                        boolean z5 = ep8Var.y;
                        int i8 = ep8Var.z;
                        int i9 = ep8Var.A;
                        sz6 sz6Var2 = ep8Var.B;
                        long j = ep8Var.C;
                        long j2 = ep8Var.D;
                        long j3 = ep8Var.E;
                        lcc lccVar = ep8Var.F;
                        icc iccVar = ep8Var.G;
                        k7f.p(h2cVar.p() || ijaVar.a.b < h2cVar.o());
                        a.s = new ep8(c94Var, i2, ijaVar, wo8Var, wo8Var2, i3, io8Var, i4, z, qqcVar, h2cVar, i5, sz6Var, f, f2, y00Var, i, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, sz6Var2, j, j2, j3, lccVar, iccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            break;
                        } catch (RemoteException e) {
                            jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void f(boolean z) {
        byte b = this.a;
    }

    @Override // vo8
    public final void g(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ip8) ((WeakReference) this.c).get()) != null) {
                        ep8 ep8Var = a.s;
                        c94 c94Var = ep8Var.a;
                        int i2 = ep8Var.b;
                        ija ijaVar = ep8Var.c;
                        wo8 wo8Var = ep8Var.d;
                        wo8 wo8Var2 = ep8Var.e;
                        int i3 = ep8Var.f;
                        io8 io8Var = ep8Var.g;
                        boolean z = ep8Var.i;
                        h2c h2cVar = ep8Var.j;
                        int i4 = ep8Var.k;
                        qqc qqcVar = ep8Var.l;
                        sz6 sz6Var = ep8Var.m;
                        float f = ep8Var.n;
                        float f2 = ep8Var.o;
                        int i5 = ep8Var.p;
                        y00 y00Var = ep8Var.q;
                        i73 i73Var = ep8Var.r;
                        rh3 rh3Var = ep8Var.s;
                        int i6 = ep8Var.t;
                        boolean z2 = ep8Var.u;
                        boolean z3 = ep8Var.v;
                        int i7 = ep8Var.w;
                        boolean z4 = ep8Var.x;
                        boolean z5 = ep8Var.y;
                        int i8 = ep8Var.z;
                        int i9 = ep8Var.A;
                        sz6 sz6Var2 = ep8Var.B;
                        long j = ep8Var.C;
                        long j2 = ep8Var.D;
                        long j3 = ep8Var.E;
                        lcc lccVar = ep8Var.F;
                        icc iccVar = ep8Var.G;
                        k7f.p(h2cVar.p() || ijaVar.a.b < h2cVar.o());
                        a.s = new ep8(c94Var, i2, ijaVar, wo8Var, wo8Var2, i3, io8Var, i, z, qqcVar, h2cVar, i4, sz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, sz6Var2, j, j2, j3, lccVar, iccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.r(i);
                            break;
                        } catch (RemoteException e) {
                            jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void h(int i) {
        byte b = this.a;
    }

    @Override // vo8
    public final void j(boolean z) {
        byte b = this.a;
    }

    @Override // vo8
    public final void l(y00 y00Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ip8) ((WeakReference) this.c).get()) != null) {
                        ep8 ep8Var = a.s;
                        c94 c94Var = ep8Var.a;
                        int i = ep8Var.b;
                        ija ijaVar = ep8Var.c;
                        wo8 wo8Var = ep8Var.d;
                        wo8 wo8Var2 = ep8Var.e;
                        int i2 = ep8Var.f;
                        io8 io8Var = ep8Var.g;
                        int i3 = ep8Var.h;
                        boolean z = ep8Var.i;
                        h2c h2cVar = ep8Var.j;
                        int i4 = ep8Var.k;
                        qqc qqcVar = ep8Var.l;
                        sz6 sz6Var = ep8Var.m;
                        float f = ep8Var.n;
                        float f2 = ep8Var.o;
                        int i5 = ep8Var.p;
                        i73 i73Var = ep8Var.r;
                        rh3 rh3Var = ep8Var.s;
                        int i6 = ep8Var.t;
                        boolean z2 = ep8Var.u;
                        boolean z3 = ep8Var.v;
                        int i7 = ep8Var.w;
                        boolean z4 = ep8Var.x;
                        boolean z5 = ep8Var.y;
                        int i8 = ep8Var.z;
                        int i9 = ep8Var.A;
                        sz6 sz6Var2 = ep8Var.B;
                        long j = ep8Var.C;
                        long j2 = ep8Var.D;
                        long j3 = ep8Var.E;
                        lcc lccVar = ep8Var.F;
                        icc iccVar = ep8Var.G;
                        k7f.p(h2cVar.p() || ijaVar.a.b < h2cVar.o());
                        a.s = new ep8(c94Var, i, ijaVar, wo8Var, wo8Var2, i2, io8Var, i3, z, qqcVar, h2cVar, i4, sz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, sz6Var2, j, j2, j3, lccVar, iccVar);
                        a.c.a(true, true);
                        try {
                            u47 u47Var = (u47) a.h.l.e;
                            d47 d47Var = u47Var.j;
                            d47Var.t();
                            d47Var.t.H().getClass();
                            ((k37) u47Var.p.b).a.setPlaybackToLocal(y00Var.b());
                            break;
                        } catch (RemoteException e) {
                            jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void m(icc iccVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ip8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(iccVar);
                        a.c.a(true, true);
                        a.d(new gi6(iccVar, (byte) 17));
                        break;
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void o(boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ip8) ((WeakReference) this.c).get()) != null) {
                        ep8 ep8Var = a.s;
                        c94 c94Var = ep8Var.a;
                        int i = ep8Var.b;
                        ija ijaVar = ep8Var.c;
                        wo8 wo8Var = ep8Var.d;
                        wo8 wo8Var2 = ep8Var.e;
                        int i2 = ep8Var.f;
                        io8 io8Var = ep8Var.g;
                        int i3 = ep8Var.h;
                        boolean z2 = ep8Var.i;
                        h2c h2cVar = ep8Var.j;
                        int i4 = ep8Var.k;
                        qqc qqcVar = ep8Var.l;
                        sz6 sz6Var = ep8Var.m;
                        float f = ep8Var.n;
                        float f2 = ep8Var.o;
                        int i5 = ep8Var.p;
                        y00 y00Var = ep8Var.q;
                        i73 i73Var = ep8Var.r;
                        rh3 rh3Var = ep8Var.s;
                        int i6 = ep8Var.t;
                        boolean z3 = ep8Var.u;
                        boolean z4 = ep8Var.v;
                        int i7 = ep8Var.w;
                        boolean z5 = ep8Var.x;
                        int i8 = ep8Var.z;
                        int i9 = ep8Var.A;
                        sz6 sz6Var2 = ep8Var.B;
                        long j = ep8Var.C;
                        long j2 = ep8Var.D;
                        long j3 = ep8Var.E;
                        lcc lccVar = ep8Var.F;
                        icc iccVar = ep8Var.G;
                        k7f.p(h2cVar.p() || ijaVar.a.b < h2cVar.o());
                        a.s = new ep8(c94Var, i, ijaVar, wo8Var, wo8Var2, i2, io8Var, i3, z2, qqcVar, h2cVar, i4, sz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z, sz6Var2, j, j2, j3, lccVar, iccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        break;
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    v37 v37Var = a.g.b;
                    yu5 L = v37Var.L();
                    for (int i = 0; i < L.size(); i++) {
                        a37 a37Var = (a37) L.get(i);
                        v37Var.y0();
                        a.c(a37Var, new gi6((byte) 16));
                    }
                    break;
                }
                break;
        }
    }

    @Override // vo8
    public final void p(int i, boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ip8) ((WeakReference) this.c).get()) != null) {
                        ep8 ep8Var = a.s;
                        a.s = ep8Var.b(i, ep8Var.z, z);
                        a.c.a(true, true);
                        try {
                            u47 u47Var = (u47) a.h.l.e;
                            d47 d47Var = u47Var.j;
                            d47Var.t();
                            u47Var.q0(d47Var.t);
                            break;
                        } catch (RemoteException e) {
                            jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void q(float f) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    ep8 ep8Var = a.s;
                    c94 c94Var = ep8Var.a;
                    int i = ep8Var.b;
                    ija ijaVar = ep8Var.c;
                    wo8 wo8Var = ep8Var.d;
                    wo8 wo8Var2 = ep8Var.e;
                    int i2 = ep8Var.f;
                    io8 io8Var = ep8Var.g;
                    int i3 = ep8Var.h;
                    boolean z = ep8Var.i;
                    h2c h2cVar = ep8Var.j;
                    int i4 = ep8Var.k;
                    qqc qqcVar = ep8Var.l;
                    sz6 sz6Var = ep8Var.m;
                    float f2 = ep8Var.n;
                    int i5 = ep8Var.p;
                    y00 y00Var = ep8Var.q;
                    i73 i73Var = ep8Var.r;
                    rh3 rh3Var = ep8Var.s;
                    int i6 = ep8Var.t;
                    boolean z2 = ep8Var.u;
                    boolean z3 = ep8Var.v;
                    int i7 = ep8Var.w;
                    boolean z4 = ep8Var.x;
                    boolean z5 = ep8Var.y;
                    int i8 = ep8Var.z;
                    int i9 = ep8Var.A;
                    sz6 sz6Var2 = ep8Var.B;
                    long j = ep8Var.C;
                    long j2 = ep8Var.D;
                    long j3 = ep8Var.E;
                    lcc lccVar = ep8Var.F;
                    icc iccVar = ep8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    k7f.p(h2cVar.p() || ijaVar.a.b < h2cVar.o());
                    a.s = new ep8(c94Var, i, ijaVar, wo8Var, wo8Var2, i2, io8Var, i3, z, qqcVar, h2cVar, i4, sz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, sz6Var2, j, j2, j3, lccVar, iccVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        break;
                    } catch (RemoteException e) {
                        jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void r(int i, kz6 kz6Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ip8) ((WeakReference) this.c).get()) != null) {
                        ep8 ep8Var = a.s;
                        c94 c94Var = ep8Var.a;
                        ija ijaVar = ep8Var.c;
                        wo8 wo8Var = ep8Var.d;
                        wo8 wo8Var2 = ep8Var.e;
                        int i2 = ep8Var.f;
                        io8 io8Var = ep8Var.g;
                        int i3 = ep8Var.h;
                        boolean z = ep8Var.i;
                        h2c h2cVar = ep8Var.j;
                        int i4 = ep8Var.k;
                        qqc qqcVar = ep8Var.l;
                        sz6 sz6Var = ep8Var.m;
                        float f = ep8Var.n;
                        float f2 = ep8Var.o;
                        int i5 = ep8Var.p;
                        y00 y00Var = ep8Var.q;
                        i73 i73Var = ep8Var.r;
                        rh3 rh3Var = ep8Var.s;
                        int i6 = ep8Var.t;
                        boolean z2 = ep8Var.u;
                        boolean z3 = ep8Var.v;
                        int i7 = ep8Var.w;
                        boolean z4 = ep8Var.x;
                        boolean z5 = ep8Var.y;
                        int i8 = ep8Var.z;
                        int i9 = ep8Var.A;
                        sz6 sz6Var2 = ep8Var.B;
                        long j = ep8Var.C;
                        long j2 = ep8Var.D;
                        long j3 = ep8Var.E;
                        lcc lccVar = ep8Var.F;
                        icc iccVar = ep8Var.G;
                        k7f.p(h2cVar.p() || ijaVar.a.b < h2cVar.o());
                        a.s = new ep8(c94Var, i, ijaVar, wo8Var, wo8Var2, i2, io8Var, i3, z, qqcVar, h2cVar, i4, sz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, sz6Var2, j, j2, j3, lccVar, iccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.o(kz6Var);
                            break;
                        } catch (RemoteException e) {
                            jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void t(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    ip8 ip8Var = (ip8) ((WeakReference) this.c).get();
                    if (ip8Var != null) {
                        ep8 ep8Var = a.s;
                        c94 U = ip8Var.U();
                        int i2 = ep8Var.b;
                        ija ijaVar = ep8Var.c;
                        wo8 wo8Var = ep8Var.d;
                        wo8 wo8Var2 = ep8Var.e;
                        int i3 = ep8Var.f;
                        io8 io8Var = ep8Var.g;
                        int i4 = ep8Var.h;
                        boolean z = ep8Var.i;
                        h2c h2cVar = ep8Var.j;
                        int i5 = ep8Var.k;
                        qqc qqcVar = ep8Var.l;
                        sz6 sz6Var = ep8Var.m;
                        float f = ep8Var.n;
                        float f2 = ep8Var.o;
                        int i6 = ep8Var.p;
                        y00 y00Var = ep8Var.q;
                        i73 i73Var = ep8Var.r;
                        rh3 rh3Var = ep8Var.s;
                        int i7 = ep8Var.t;
                        boolean z2 = ep8Var.u;
                        boolean z3 = ep8Var.v;
                        int i8 = ep8Var.w;
                        boolean z4 = ep8Var.y;
                        int i9 = ep8Var.z;
                        sz6 sz6Var2 = ep8Var.B;
                        long j = ep8Var.C;
                        long j2 = ep8Var.D;
                        long j3 = ep8Var.E;
                        lcc lccVar = ep8Var.F;
                        icc iccVar = ep8Var.G;
                        boolean z5 = false;
                        if (i == 3 && z3 && i9 == 0) {
                            z5 = true;
                        }
                        k7f.p(h2cVar.p() || ijaVar.a.b < h2cVar.o());
                        a.s = new ep8(U, i2, ijaVar, wo8Var, wo8Var2, i3, io8Var, i4, z, qqcVar, h2cVar, i5, sz6Var, f, f2, y00Var, i6, i73Var, rh3Var, i7, z2, z3, i8, i9, i, z5, z4, sz6Var2, j, j2, j3, lccVar, iccVar);
                        a.c.a(true, true);
                        try {
                            j80 j80Var = a.h.l;
                            ip8Var.U();
                            u47 u47Var = (u47) j80Var.e;
                            d47 d47Var = u47Var.j;
                            d47Var.t();
                            u47Var.q0(d47Var.t);
                            break;
                        } catch (RemoteException e) {
                            jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void v(boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ip8) ((WeakReference) this.c).get()) != null) {
                        ep8 ep8Var = a.s;
                        c94 c94Var = ep8Var.a;
                        int i = ep8Var.b;
                        ija ijaVar = ep8Var.c;
                        wo8 wo8Var = ep8Var.d;
                        wo8 wo8Var2 = ep8Var.e;
                        int i2 = ep8Var.f;
                        io8 io8Var = ep8Var.g;
                        int i3 = ep8Var.h;
                        h2c h2cVar = ep8Var.j;
                        int i4 = ep8Var.k;
                        qqc qqcVar = ep8Var.l;
                        sz6 sz6Var = ep8Var.m;
                        float f = ep8Var.n;
                        float f2 = ep8Var.o;
                        int i5 = ep8Var.p;
                        y00 y00Var = ep8Var.q;
                        i73 i73Var = ep8Var.r;
                        rh3 rh3Var = ep8Var.s;
                        int i6 = ep8Var.t;
                        boolean z2 = ep8Var.u;
                        boolean z3 = ep8Var.v;
                        int i7 = ep8Var.w;
                        boolean z4 = ep8Var.x;
                        boolean z5 = ep8Var.y;
                        int i8 = ep8Var.z;
                        int i9 = ep8Var.A;
                        sz6 sz6Var2 = ep8Var.B;
                        long j = ep8Var.C;
                        long j2 = ep8Var.D;
                        long j3 = ep8Var.E;
                        lcc lccVar = ep8Var.F;
                        icc iccVar = ep8Var.G;
                        k7f.p(h2cVar.p() || ijaVar.a.b < h2cVar.o());
                        a.s = new ep8(c94Var, i, ijaVar, wo8Var, wo8Var2, i2, io8Var, i3, z, qqcVar, h2cVar, i4, sz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, sz6Var2, j, j2, j3, lccVar, iccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.s(z);
                            break;
                        } catch (RemoteException e) {
                            jqd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void x(i73 i73Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ip8) ((WeakReference) this.c).get()) != null) {
                        ep8 ep8Var = a.s;
                        c94 c94Var = ep8Var.a;
                        int i = ep8Var.b;
                        ija ijaVar = ep8Var.c;
                        wo8 wo8Var = ep8Var.d;
                        wo8 wo8Var2 = ep8Var.e;
                        int i2 = ep8Var.f;
                        io8 io8Var = ep8Var.g;
                        int i3 = ep8Var.h;
                        boolean z = ep8Var.i;
                        h2c h2cVar = ep8Var.j;
                        int i4 = ep8Var.k;
                        qqc qqcVar = ep8Var.l;
                        sz6 sz6Var = ep8Var.m;
                        float f = ep8Var.n;
                        float f2 = ep8Var.o;
                        int i5 = ep8Var.p;
                        y00 y00Var = ep8Var.q;
                        rh3 rh3Var = ep8Var.s;
                        int i6 = ep8Var.t;
                        boolean z2 = ep8Var.u;
                        boolean z3 = ep8Var.v;
                        int i7 = ep8Var.w;
                        boolean z4 = ep8Var.x;
                        boolean z5 = ep8Var.y;
                        int i8 = ep8Var.z;
                        int i9 = ep8Var.A;
                        sz6 sz6Var2 = ep8Var.B;
                        long j = ep8Var.C;
                        long j2 = ep8Var.D;
                        long j3 = ep8Var.E;
                        lcc lccVar = ep8Var.F;
                        icc iccVar = ep8Var.G;
                        k7f.p(h2cVar.p() || ijaVar.a.b < h2cVar.o());
                        a.s = new ep8(c94Var, i, ijaVar, wo8Var, wo8Var2, i2, io8Var, i3, z, qqcVar, h2cVar, i4, sz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, sz6Var2, j, j2, j3, lccVar, iccVar);
                        a.c.a(true, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // vo8
    public final void z(lcc lccVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                d47 a = a();
                if (a != null) {
                    a.t();
                    if (((ip8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.a(lccVar);
                        a.c.a(true, false);
                        a.d(new gi6(lccVar, (byte) 15));
                        break;
                    }
                }
                break;
        }
    }

    private final void h0() {
    }

    public pu6(qu6 qu6Var, q94 q94Var) {
        this.c = qu6Var;
        this.b = q94Var;
    }

    private final void I(uo8 uo8Var) {
    }

    private final void N(boolean z) {
    }

    private final void O(boolean z) {
    }

    private final void Q(boolean z) {
    }

    private final void S(sz6 sz6Var) {
    }

    private final void T(km7 km7Var) {
    }

    private final void U(km7 km7Var) {
    }

    private final void W(io8 io8Var) {
    }

    private final void X(int i) {
    }

    private final void Y(int i) {
    }

    private final void Z(c94 c94Var) {
    }

    private final void a0(c94 c94Var) {
    }

    private final void b0(c94 c94Var) {
    }

    private final void e0(sz6 sz6Var) {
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

    private final void n(to8 to8Var) {
    }

    private final void o0(icc iccVar) {
    }

    private final void p0(lcc lccVar) {
    }

    private final void q0(qqc qqcVar) {
    }

    private final void r0(float f) {
    }

    private final void s(i73 i73Var) {
    }

    private final void u(ii9 ii9Var) {
    }

    private final void w(ii9 ii9Var) {
    }

    private final void y(uo8 uo8Var) {
    }

    private final void R(int i, kz6 kz6Var) {
    }

    private final void V(int i, boolean z) {
    }

    private final void c0(int i, boolean z) {
    }

    private final void d0(int i, boolean z) {
    }

    private final void m0(int i, int i2) {
    }

    private final void n0(h2c h2cVar, int i) {
    }
}
