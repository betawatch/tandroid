// default package

import android.os.RemoteException;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class or6 implements rk8 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;

    public or6(b17 b17Var, el8 el8Var) {
        this.b = new WeakReference(b17Var);
        this.c = new WeakReference(el8Var);
    }

    @Override // rk8
    public final void A(int i, sk8 sk8Var, sk8 sk8Var2) {
        h7c h7cVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                pr6 pr6Var = (pr6) obj;
                if (i == 1) {
                    long j = pr6Var.c;
                    if (j != -9223372036854775807L) {
                        pr6Var.c(j, sk8Var.f);
                    }
                    pr6Var.c = ((y74) this.b).g() ? sk8Var2.f : -9223372036854775807L;
                    gl.r(pr6Var.e);
                    break;
                }
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((el8) ((WeakReference) obj).get()) != null) {
                        al8 al8Var = h.s;
                        k74 k74Var = al8Var.a;
                        int i2 = al8Var.b;
                        bfa bfaVar = al8Var.c;
                        ek8 ek8Var = al8Var.g;
                        int i3 = al8Var.h;
                        boolean z2 = al8Var.i;
                        exb exbVar = al8Var.j;
                        int i4 = al8Var.k;
                        nlc nlcVar = al8Var.l;
                        qw6 qw6Var = al8Var.m;
                        float f = al8Var.n;
                        float f2 = al8Var.o;
                        int i5 = al8Var.p;
                        a00 a00Var = al8Var.q;
                        t53 t53Var = al8Var.r;
                        cg3 cg3Var = al8Var.s;
                        int i6 = al8Var.t;
                        boolean z3 = al8Var.u;
                        boolean z4 = al8Var.v;
                        int i7 = al8Var.w;
                        boolean z5 = al8Var.x;
                        boolean z6 = al8Var.y;
                        int i8 = al8Var.z;
                        int i9 = al8Var.A;
                        qw6 qw6Var2 = al8Var.B;
                        long j2 = al8Var.C;
                        long j3 = al8Var.D;
                        long j4 = al8Var.E;
                        k7c k7cVar = al8Var.F;
                        h7c h7cVar2 = al8Var.G;
                        try {
                            if (!exbVar.p()) {
                                h7cVar = h7cVar2;
                                if (bfaVar.a.b >= exbVar.o()) {
                                    z = false;
                                    y1f.p(z);
                                    h.s = new al8(k74Var, i2, bfaVar, sk8Var, sk8Var2, i, ek8Var, i3, z2, nlcVar, exbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, qw6Var2, j2, j3, j4, k7cVar, h7cVar);
                                    h.c.a(true, true);
                                    t17 t17Var = (t17) h.h.l.e;
                                    b17 b17Var = t17Var.j;
                                    b17Var.t();
                                    t17Var.q0(b17Var.t);
                                    break;
                                }
                            } else {
                                h7cVar = h7cVar2;
                            }
                            t17 t17Var2 = (t17) h.h.l.e;
                            b17 b17Var2 = t17Var2.j;
                            b17Var2.t();
                            t17Var2.q0(b17Var2.t);
                        } catch (RemoteException e) {
                            bld.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        z = true;
                        y1f.p(z);
                        h.s = new al8(k74Var, i2, bfaVar, sk8Var, sk8Var2, i, ek8Var, i3, z2, nlcVar, exbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z6, qw6Var2, j2, j3, j4, k7cVar, h7cVar);
                        h.c.a(true, true);
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void B(qw6 qw6Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((el8) ((WeakReference) this.c).get()) != null) {
                        al8 al8Var = h.s;
                        k74 k74Var = al8Var.a;
                        int i = al8Var.b;
                        bfa bfaVar = al8Var.c;
                        sk8 sk8Var = al8Var.d;
                        sk8 sk8Var2 = al8Var.e;
                        int i2 = al8Var.f;
                        ek8 ek8Var = al8Var.g;
                        int i3 = al8Var.h;
                        boolean z = al8Var.i;
                        exb exbVar = al8Var.j;
                        int i4 = al8Var.k;
                        nlc nlcVar = al8Var.l;
                        qw6 qw6Var2 = al8Var.m;
                        float f = al8Var.n;
                        float f2 = al8Var.o;
                        int i5 = al8Var.p;
                        a00 a00Var = al8Var.q;
                        t53 t53Var = al8Var.r;
                        cg3 cg3Var = al8Var.s;
                        int i6 = al8Var.t;
                        boolean z2 = al8Var.u;
                        boolean z3 = al8Var.v;
                        int i7 = al8Var.w;
                        boolean z4 = al8Var.x;
                        boolean z5 = al8Var.y;
                        int i8 = al8Var.z;
                        int i9 = al8Var.A;
                        long j = al8Var.C;
                        long j2 = al8Var.D;
                        long j3 = al8Var.E;
                        k7c k7cVar = al8Var.F;
                        h7c h7cVar = al8Var.G;
                        y1f.p(exbVar.p() || bfaVar.a.b < exbVar.o());
                        h.s = new al8(k74Var, i, bfaVar, sk8Var, sk8Var2, i2, ek8Var, i3, z, nlcVar, exbVar, i4, qw6Var2, f, f2, a00Var, i5, t53Var, cg3Var, i6, z2, z3, i7, i8, i9, z4, z5, qw6Var, j, j2, j3, k7cVar, h7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.v();
                            break;
                        } catch (RemoteException e) {
                            bld.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void C(qw6 qw6Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    al8 al8Var = h.s;
                    k74 k74Var = al8Var.a;
                    int i = al8Var.b;
                    bfa bfaVar = al8Var.c;
                    sk8 sk8Var = al8Var.d;
                    sk8 sk8Var2 = al8Var.e;
                    int i2 = al8Var.f;
                    ek8 ek8Var = al8Var.g;
                    int i3 = al8Var.h;
                    boolean z = al8Var.i;
                    exb exbVar = al8Var.j;
                    int i4 = al8Var.k;
                    nlc nlcVar = al8Var.l;
                    float f = al8Var.n;
                    float f2 = al8Var.o;
                    int i5 = al8Var.p;
                    a00 a00Var = al8Var.q;
                    t53 t53Var = al8Var.r;
                    cg3 cg3Var = al8Var.s;
                    int i6 = al8Var.t;
                    boolean z2 = al8Var.u;
                    boolean z3 = al8Var.v;
                    int i7 = al8Var.w;
                    boolean z4 = al8Var.x;
                    boolean z5 = al8Var.y;
                    int i8 = al8Var.z;
                    int i9 = al8Var.A;
                    qw6 qw6Var2 = al8Var.B;
                    long j = al8Var.C;
                    long j2 = al8Var.D;
                    long j3 = al8Var.E;
                    k7c k7cVar = al8Var.F;
                    h7c h7cVar = al8Var.G;
                    y1f.p(exbVar.p() || bfaVar.a.b < exbVar.o());
                    h.s = new al8(k74Var, i, bfaVar, sk8Var, sk8Var2, i2, ek8Var, i3, z, nlcVar, exbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z2, z3, i7, i8, i9, z4, z5, qw6Var2, j, j2, j3, k7cVar, h7cVar);
                    h.c.a(true, true);
                    try {
                        h.h.l.q(qw6Var);
                        break;
                    } catch (RemoteException e) {
                        bld.d("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void D(exb exbVar, int i) {
        h7c h7cVar;
        boolean z;
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    el8 el8Var = (el8) ((WeakReference) this.c).get();
                    if (el8Var != null) {
                        bfa R0 = el8Var.R0();
                        if (i == 0 && h.s.j.p()) {
                            al8 al8Var = h.s;
                            k74 k74Var = al8Var.a;
                            int i2 = al8Var.b;
                            bfa bfaVar = al8Var.c;
                            int i3 = al8Var.f;
                            ek8 ek8Var = al8Var.g;
                            int i4 = al8Var.h;
                            boolean z2 = al8Var.i;
                            exb exbVar2 = al8Var.j;
                            int i5 = al8Var.k;
                            nlc nlcVar = al8Var.l;
                            qw6 qw6Var = al8Var.m;
                            float f = al8Var.n;
                            float f2 = al8Var.o;
                            int i6 = al8Var.p;
                            a00 a00Var = al8Var.q;
                            t53 t53Var = al8Var.r;
                            cg3 cg3Var = al8Var.s;
                            int i7 = al8Var.t;
                            boolean z3 = al8Var.u;
                            boolean z4 = al8Var.v;
                            int i8 = al8Var.w;
                            boolean z5 = al8Var.x;
                            boolean z6 = al8Var.y;
                            int i9 = al8Var.z;
                            int i10 = al8Var.A;
                            qw6 qw6Var2 = al8Var.B;
                            long j = al8Var.C;
                            long j2 = al8Var.D;
                            long j3 = al8Var.E;
                            k7c k7cVar = al8Var.F;
                            h7c h7cVar2 = al8Var.G;
                            sk8 sk8Var = al8Var.e;
                            sk8 sk8Var2 = R0.a;
                            if (exbVar2.p()) {
                                h7cVar = h7cVar2;
                            } else {
                                h7cVar = h7cVar2;
                                if (bfaVar.a.b >= exbVar2.o()) {
                                    z = false;
                                    y1f.p(z);
                                    h.s = new al8(k74Var, i2, bfaVar, sk8Var, sk8Var2, i3, ek8Var, i4, z2, nlcVar, exbVar2, i5, qw6Var, f, f2, a00Var, i6, t53Var, cg3Var, i7, z3, z4, i8, i9, i10, z5, z6, qw6Var2, j, j2, j3, k7cVar, h7cVar);
                                }
                            }
                            z = true;
                            y1f.p(z);
                            h.s = new al8(k74Var, i2, bfaVar, sk8Var, sk8Var2, i3, ek8Var, i4, z2, nlcVar, exbVar2, i5, qw6Var, f, f2, a00Var, i6, t53Var, cg3Var, i7, z3, z4, i8, i9, i10, z5, z6, qw6Var2, j, j2, j3, k7cVar, h7cVar);
                        }
                        h.s = h.s.c(exbVar, R0, i);
                        h.c.a(false, true);
                        try {
                            h.h.l.t(exbVar);
                            break;
                        } catch (RemoteException e) {
                            bld.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void E(k74 k74Var) {
        byte b = this.a;
    }

    @Override // rk8
    public final void F(k74 k74Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((el8) ((WeakReference) this.c).get()) != null) {
                        al8 al8Var = h.s;
                        int i = al8Var.b;
                        bfa bfaVar = al8Var.c;
                        sk8 sk8Var = al8Var.d;
                        sk8 sk8Var2 = al8Var.e;
                        int i2 = al8Var.f;
                        ek8 ek8Var = al8Var.g;
                        int i3 = al8Var.h;
                        boolean z = al8Var.i;
                        exb exbVar = al8Var.j;
                        int i4 = al8Var.k;
                        nlc nlcVar = al8Var.l;
                        qw6 qw6Var = al8Var.m;
                        float f = al8Var.n;
                        float f2 = al8Var.o;
                        int i5 = al8Var.p;
                        a00 a00Var = al8Var.q;
                        t53 t53Var = al8Var.r;
                        cg3 cg3Var = al8Var.s;
                        int i6 = al8Var.t;
                        boolean z2 = al8Var.u;
                        boolean z3 = al8Var.v;
                        int i7 = al8Var.w;
                        boolean z4 = al8Var.x;
                        boolean z5 = al8Var.y;
                        int i8 = al8Var.z;
                        int i9 = al8Var.A;
                        qw6 qw6Var2 = al8Var.B;
                        long j = al8Var.C;
                        long j2 = al8Var.D;
                        long j3 = al8Var.E;
                        k7c k7cVar = al8Var.F;
                        h7c h7cVar = al8Var.G;
                        y1f.p(exbVar.p() || bfaVar.a.b < exbVar.o());
                        h.s = new al8(k74Var, i, bfaVar, sk8Var, sk8Var2, i2, ek8Var, i3, z, nlcVar, exbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z2, z3, i7, i8, i9, z4, z5, qw6Var2, j, j2, j3, k7cVar, h7cVar);
                        h.c.a(true, true);
                        try {
                            t17 t17Var = (t17) h.h.l.e;
                            b17 b17Var = t17Var.j;
                            b17Var.t();
                            t17Var.q0(b17Var.t);
                            break;
                        } catch (RemoteException e) {
                            bld.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void G(de9 de9Var) {
        byte b = this.a;
    }

    @Override // rk8
    public final void H(int i, boolean z) {
        byte b = this.a;
    }

    @Override // rk8
    public final void J(ek8 ek8Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((el8) ((WeakReference) this.c).get()) != null) {
                        al8 al8Var = h.s;
                        k74 k74Var = al8Var.a;
                        int i = al8Var.b;
                        bfa bfaVar = al8Var.c;
                        sk8 sk8Var = al8Var.d;
                        sk8 sk8Var2 = al8Var.e;
                        int i2 = al8Var.f;
                        int i3 = al8Var.h;
                        boolean z = al8Var.i;
                        exb exbVar = al8Var.j;
                        int i4 = al8Var.k;
                        nlc nlcVar = al8Var.l;
                        qw6 qw6Var = al8Var.m;
                        float f = al8Var.n;
                        float f2 = al8Var.o;
                        int i5 = al8Var.p;
                        a00 a00Var = al8Var.q;
                        t53 t53Var = al8Var.r;
                        cg3 cg3Var = al8Var.s;
                        int i6 = al8Var.t;
                        boolean z2 = al8Var.u;
                        boolean z3 = al8Var.v;
                        int i7 = al8Var.w;
                        boolean z4 = al8Var.x;
                        boolean z5 = al8Var.y;
                        int i8 = al8Var.z;
                        int i9 = al8Var.A;
                        qw6 qw6Var2 = al8Var.B;
                        long j = al8Var.C;
                        long j2 = al8Var.D;
                        long j3 = al8Var.E;
                        k7c k7cVar = al8Var.F;
                        h7c h7cVar = al8Var.G;
                        y1f.p(exbVar.p() || bfaVar.a.b < exbVar.o());
                        h.s = new al8(k74Var, i, bfaVar, sk8Var, sk8Var2, i2, ek8Var, i3, z, nlcVar, exbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z2, z3, i7, i8, i9, z4, z5, qw6Var2, j, j2, j3, k7cVar, h7cVar);
                        h.c.a(true, true);
                        try {
                            t17 t17Var = (t17) h.h.l.e;
                            b17 b17Var = t17Var.j;
                            b17Var.t();
                            t17Var.q0(b17Var.t);
                            break;
                        } catch (RemoteException e) {
                            bld.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void K(pk8 pk8Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((el8) ((WeakReference) this.c).get()) != null) {
                        h.f(pk8Var);
                        break;
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void L(gj7 gj7Var) {
        byte b = this.a;
    }

    @Override // rk8
    public final void M(int i, int i2) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((el8) ((WeakReference) this.c).get()) != null) {
                        h.d(new xl0(i, i2, (byte) 3));
                        break;
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void P(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                y74 y74Var = (y74) this.b;
                pr6 pr6Var = (pr6) obj;
                f96 f96Var = pr6Var.e;
                if (z) {
                    pr6Var.c = y74Var.k();
                } else {
                    long k = y74Var.k();
                    long j = pr6Var.c;
                    if (j != -9223372036854775807L && k > j) {
                        pr6Var.c(j, k);
                    }
                    pr6Var.c = -9223372036854775807L;
                }
                gl.r(f96Var);
                if (!z) {
                    gl.e3(f96Var, 60000L);
                    break;
                }
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((el8) ((WeakReference) obj).get()) != null) {
                        al8 al8Var = h.s;
                        k74 k74Var = al8Var.a;
                        int i = al8Var.b;
                        bfa bfaVar = al8Var.c;
                        sk8 sk8Var = al8Var.d;
                        sk8 sk8Var2 = al8Var.e;
                        int i2 = al8Var.f;
                        ek8 ek8Var = al8Var.g;
                        int i3 = al8Var.h;
                        boolean z2 = al8Var.i;
                        exb exbVar = al8Var.j;
                        int i4 = al8Var.k;
                        nlc nlcVar = al8Var.l;
                        qw6 qw6Var = al8Var.m;
                        float f = al8Var.n;
                        float f2 = al8Var.o;
                        int i5 = al8Var.p;
                        a00 a00Var = al8Var.q;
                        t53 t53Var = al8Var.r;
                        cg3 cg3Var = al8Var.s;
                        int i6 = al8Var.t;
                        boolean z3 = al8Var.u;
                        boolean z4 = al8Var.v;
                        int i7 = al8Var.w;
                        boolean z5 = al8Var.y;
                        int i8 = al8Var.z;
                        int i9 = al8Var.A;
                        qw6 qw6Var2 = al8Var.B;
                        long j2 = al8Var.C;
                        long j3 = al8Var.D;
                        long j4 = al8Var.E;
                        k7c k7cVar = al8Var.F;
                        h7c h7cVar = al8Var.G;
                        y1f.p(exbVar.p() || bfaVar.a.b < exbVar.o());
                        h.s = new al8(k74Var, i, bfaVar, sk8Var, sk8Var2, i2, ek8Var, i3, z2, nlcVar, exbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z, z5, qw6Var2, j2, j3, j4, k7cVar, h7cVar);
                        h.c.a(true, true);
                        try {
                            t17 t17Var = (t17) h.h.l.e;
                            b17 b17Var = t17Var.j;
                            b17Var.t();
                            t17Var.q0(b17Var.t);
                        } catch (RemoteException e) {
                            bld.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        h.r();
                        break;
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void a(nlc nlcVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    al8 al8Var = h.s;
                    k74 k74Var = al8Var.a;
                    int i = al8Var.b;
                    bfa bfaVar = al8Var.c;
                    sk8 sk8Var = al8Var.d;
                    sk8 sk8Var2 = al8Var.e;
                    int i2 = al8Var.f;
                    ek8 ek8Var = al8Var.g;
                    int i3 = al8Var.h;
                    boolean z = al8Var.i;
                    exb exbVar = al8Var.j;
                    int i4 = al8Var.k;
                    qw6 qw6Var = al8Var.m;
                    float f = al8Var.n;
                    float f2 = al8Var.o;
                    int i5 = al8Var.p;
                    a00 a00Var = al8Var.q;
                    t53 t53Var = al8Var.r;
                    cg3 cg3Var = al8Var.s;
                    int i6 = al8Var.t;
                    boolean z2 = al8Var.u;
                    boolean z3 = al8Var.v;
                    int i7 = al8Var.w;
                    boolean z4 = al8Var.x;
                    boolean z5 = al8Var.y;
                    int i8 = al8Var.z;
                    int i9 = al8Var.A;
                    qw6 qw6Var2 = al8Var.B;
                    long j = al8Var.C;
                    long j2 = al8Var.D;
                    long j3 = al8Var.E;
                    k7c k7cVar = al8Var.F;
                    h7c h7cVar = al8Var.G;
                    y1f.p(exbVar.p() || bfaVar.a.b < exbVar.o());
                    h.s = new al8(k74Var, i, bfaVar, sk8Var, sk8Var2, i2, ek8Var, i3, z, nlcVar, exbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z2, z3, i7, i8, i9, z4, z5, qw6Var2, j, j2, j3, k7cVar, h7cVar);
                    h.c.a(true, true);
                    try {
                        h.h.l.getClass();
                        break;
                    } catch (RemoteException e) {
                        bld.d("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void b(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((el8) ((WeakReference) this.c).get()) != null) {
                        al8 al8Var = h.s;
                        h.s = al8Var.b(al8Var.w, i, al8Var.v);
                        h.c.a(true, true);
                        try {
                            t17 t17Var = (t17) h.h.l.e;
                            b17 b17Var = t17Var.j;
                            b17Var.t();
                            t17Var.q0(b17Var.t);
                            break;
                        } catch (RemoteException e) {
                            bld.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void c(qk8 qk8Var) {
        byte b = this.a;
    }

    @Override // rk8
    public final void d(boolean z) {
        byte b = this.a;
    }

    @Override // rk8
    public final void e(int i) {
        byte b = this.a;
    }

    @Override // rk8
    public final void f(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((el8) ((WeakReference) this.c).get()) != null) {
                        al8 al8Var = h.s;
                        k74 k74Var = al8Var.a;
                        int i2 = al8Var.b;
                        bfa bfaVar = al8Var.c;
                        sk8 sk8Var = al8Var.d;
                        sk8 sk8Var2 = al8Var.e;
                        int i3 = al8Var.f;
                        ek8 ek8Var = al8Var.g;
                        int i4 = al8Var.h;
                        boolean z = al8Var.i;
                        exb exbVar = al8Var.j;
                        int i5 = al8Var.k;
                        nlc nlcVar = al8Var.l;
                        qw6 qw6Var = al8Var.m;
                        float f = al8Var.n;
                        float f2 = al8Var.o;
                        a00 a00Var = al8Var.q;
                        t53 t53Var = al8Var.r;
                        cg3 cg3Var = al8Var.s;
                        int i6 = al8Var.t;
                        boolean z2 = al8Var.u;
                        boolean z3 = al8Var.v;
                        int i7 = al8Var.w;
                        boolean z4 = al8Var.x;
                        boolean z5 = al8Var.y;
                        int i8 = al8Var.z;
                        int i9 = al8Var.A;
                        qw6 qw6Var2 = al8Var.B;
                        long j = al8Var.C;
                        long j2 = al8Var.D;
                        long j3 = al8Var.E;
                        k7c k7cVar = al8Var.F;
                        h7c h7cVar = al8Var.G;
                        y1f.p(exbVar.p() || bfaVar.a.b < exbVar.o());
                        h.s = new al8(k74Var, i2, bfaVar, sk8Var, sk8Var2, i3, ek8Var, i4, z, nlcVar, exbVar, i5, qw6Var, f, f2, a00Var, i, t53Var, cg3Var, i6, z2, z3, i7, i8, i9, z4, z5, qw6Var2, j, j2, j3, k7cVar, h7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.getClass();
                            break;
                        } catch (RemoteException e) {
                            bld.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void g(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((el8) ((WeakReference) this.c).get()) != null) {
                        al8 al8Var = h.s;
                        k74 k74Var = al8Var.a;
                        int i2 = al8Var.b;
                        bfa bfaVar = al8Var.c;
                        sk8 sk8Var = al8Var.d;
                        sk8 sk8Var2 = al8Var.e;
                        int i3 = al8Var.f;
                        ek8 ek8Var = al8Var.g;
                        boolean z = al8Var.i;
                        exb exbVar = al8Var.j;
                        int i4 = al8Var.k;
                        nlc nlcVar = al8Var.l;
                        qw6 qw6Var = al8Var.m;
                        float f = al8Var.n;
                        float f2 = al8Var.o;
                        int i5 = al8Var.p;
                        a00 a00Var = al8Var.q;
                        t53 t53Var = al8Var.r;
                        cg3 cg3Var = al8Var.s;
                        int i6 = al8Var.t;
                        boolean z2 = al8Var.u;
                        boolean z3 = al8Var.v;
                        int i7 = al8Var.w;
                        boolean z4 = al8Var.x;
                        boolean z5 = al8Var.y;
                        int i8 = al8Var.z;
                        int i9 = al8Var.A;
                        qw6 qw6Var2 = al8Var.B;
                        long j = al8Var.C;
                        long j2 = al8Var.D;
                        long j3 = al8Var.E;
                        k7c k7cVar = al8Var.F;
                        h7c h7cVar = al8Var.G;
                        y1f.p(exbVar.p() || bfaVar.a.b < exbVar.o());
                        h.s = new al8(k74Var, i2, bfaVar, sk8Var, sk8Var2, i3, ek8Var, i, z, nlcVar, exbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z2, z3, i7, i8, i9, z4, z5, qw6Var2, j, j2, j3, k7cVar, h7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.r(i);
                            break;
                        } catch (RemoteException e) {
                            bld.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    public final b17 h() {
        return (b17) ((WeakReference) this.b).get();
    }

    @Override // rk8
    public final void i(boolean z) {
        byte b = this.a;
    }

    @Override // rk8
    public final void l(a00 a00Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((el8) ((WeakReference) this.c).get()) != null) {
                        al8 al8Var = h.s;
                        k74 k74Var = al8Var.a;
                        int i = al8Var.b;
                        bfa bfaVar = al8Var.c;
                        sk8 sk8Var = al8Var.d;
                        sk8 sk8Var2 = al8Var.e;
                        int i2 = al8Var.f;
                        ek8 ek8Var = al8Var.g;
                        int i3 = al8Var.h;
                        boolean z = al8Var.i;
                        exb exbVar = al8Var.j;
                        int i4 = al8Var.k;
                        nlc nlcVar = al8Var.l;
                        qw6 qw6Var = al8Var.m;
                        float f = al8Var.n;
                        float f2 = al8Var.o;
                        int i5 = al8Var.p;
                        t53 t53Var = al8Var.r;
                        cg3 cg3Var = al8Var.s;
                        int i6 = al8Var.t;
                        boolean z2 = al8Var.u;
                        boolean z3 = al8Var.v;
                        int i7 = al8Var.w;
                        boolean z4 = al8Var.x;
                        boolean z5 = al8Var.y;
                        int i8 = al8Var.z;
                        int i9 = al8Var.A;
                        qw6 qw6Var2 = al8Var.B;
                        long j = al8Var.C;
                        long j2 = al8Var.D;
                        long j3 = al8Var.E;
                        k7c k7cVar = al8Var.F;
                        h7c h7cVar = al8Var.G;
                        y1f.p(exbVar.p() || bfaVar.a.b < exbVar.o());
                        h.s = new al8(k74Var, i, bfaVar, sk8Var, sk8Var2, i2, ek8Var, i3, z, nlcVar, exbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z2, z3, i7, i8, i9, z4, z5, qw6Var2, j, j2, j3, k7cVar, h7cVar);
                        h.c.a(true, true);
                        try {
                            t17 t17Var = (t17) h.h.l.e;
                            b17 b17Var = t17Var.j;
                            b17Var.t();
                            b17Var.t.H().getClass();
                            ((j07) t17Var.p.b).a.setPlaybackToLocal(a00Var.b());
                            break;
                        } catch (RemoteException e) {
                            bld.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void m(h7c h7cVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((el8) ((WeakReference) this.c).get()) != null) {
                        h.s = h.s.d(h7cVar);
                        h.c.a(true, true);
                        h.d(new te6(h7cVar, (byte) 16));
                        break;
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void o(boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((el8) ((WeakReference) this.c).get()) != null) {
                        al8 al8Var = h.s;
                        k74 k74Var = al8Var.a;
                        int i = al8Var.b;
                        bfa bfaVar = al8Var.c;
                        sk8 sk8Var = al8Var.d;
                        sk8 sk8Var2 = al8Var.e;
                        int i2 = al8Var.f;
                        ek8 ek8Var = al8Var.g;
                        int i3 = al8Var.h;
                        boolean z2 = al8Var.i;
                        exb exbVar = al8Var.j;
                        int i4 = al8Var.k;
                        nlc nlcVar = al8Var.l;
                        qw6 qw6Var = al8Var.m;
                        float f = al8Var.n;
                        float f2 = al8Var.o;
                        int i5 = al8Var.p;
                        a00 a00Var = al8Var.q;
                        t53 t53Var = al8Var.r;
                        cg3 cg3Var = al8Var.s;
                        int i6 = al8Var.t;
                        boolean z3 = al8Var.u;
                        boolean z4 = al8Var.v;
                        int i7 = al8Var.w;
                        boolean z5 = al8Var.x;
                        int i8 = al8Var.z;
                        int i9 = al8Var.A;
                        qw6 qw6Var2 = al8Var.B;
                        long j = al8Var.C;
                        long j2 = al8Var.D;
                        long j3 = al8Var.E;
                        k7c k7cVar = al8Var.F;
                        h7c h7cVar = al8Var.G;
                        y1f.p(exbVar.p() || bfaVar.a.b < exbVar.o());
                        h.s = new al8(k74Var, i, bfaVar, sk8Var, sk8Var2, i2, ek8Var, i3, z2, nlcVar, exbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z3, z4, i7, i8, i9, z5, z, qw6Var2, j, j2, j3, k7cVar, h7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.getClass();
                        } catch (RemoteException e) {
                            bld.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        h.r();
                        break;
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    u07 u07Var = h.g.b;
                    or5 N = u07Var.N();
                    for (int i = 0; i < N.size(); i++) {
                        a07 a07Var = (a07) N.get(i);
                        u07Var.F0();
                        h.c(a07Var, new te6((byte) 15));
                    }
                    break;
                }
                break;
        }
    }

    @Override // rk8
    public final void p(int i, boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((el8) ((WeakReference) this.c).get()) != null) {
                        al8 al8Var = h.s;
                        h.s = al8Var.b(i, al8Var.z, z);
                        h.c.a(true, true);
                        try {
                            t17 t17Var = (t17) h.h.l.e;
                            b17 b17Var = t17Var.j;
                            b17Var.t();
                            t17Var.q0(b17Var.t);
                            break;
                        } catch (RemoteException e) {
                            bld.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void q(float f) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    al8 al8Var = h.s;
                    k74 k74Var = al8Var.a;
                    int i = al8Var.b;
                    bfa bfaVar = al8Var.c;
                    sk8 sk8Var = al8Var.d;
                    sk8 sk8Var2 = al8Var.e;
                    int i2 = al8Var.f;
                    ek8 ek8Var = al8Var.g;
                    int i3 = al8Var.h;
                    boolean z = al8Var.i;
                    exb exbVar = al8Var.j;
                    int i4 = al8Var.k;
                    nlc nlcVar = al8Var.l;
                    qw6 qw6Var = al8Var.m;
                    float f2 = al8Var.n;
                    int i5 = al8Var.p;
                    a00 a00Var = al8Var.q;
                    t53 t53Var = al8Var.r;
                    cg3 cg3Var = al8Var.s;
                    int i6 = al8Var.t;
                    boolean z2 = al8Var.u;
                    boolean z3 = al8Var.v;
                    int i7 = al8Var.w;
                    boolean z4 = al8Var.x;
                    boolean z5 = al8Var.y;
                    int i8 = al8Var.z;
                    int i9 = al8Var.A;
                    qw6 qw6Var2 = al8Var.B;
                    long j = al8Var.C;
                    long j2 = al8Var.D;
                    long j3 = al8Var.E;
                    k7c k7cVar = al8Var.F;
                    h7c h7cVar = al8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    y1f.p(exbVar.p() || bfaVar.a.b < exbVar.o());
                    h.s = new al8(k74Var, i, bfaVar, sk8Var, sk8Var2, i2, ek8Var, i3, z, nlcVar, exbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z2, z3, i7, i8, i9, z4, z5, qw6Var2, j, j2, j3, k7cVar, h7cVar);
                    h.c.a(true, true);
                    try {
                        h.h.l.getClass();
                        break;
                    } catch (RemoteException e) {
                        bld.d("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void r(int i, iw6 iw6Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((el8) ((WeakReference) this.c).get()) != null) {
                        al8 al8Var = h.s;
                        k74 k74Var = al8Var.a;
                        bfa bfaVar = al8Var.c;
                        sk8 sk8Var = al8Var.d;
                        sk8 sk8Var2 = al8Var.e;
                        int i2 = al8Var.f;
                        ek8 ek8Var = al8Var.g;
                        int i3 = al8Var.h;
                        boolean z = al8Var.i;
                        exb exbVar = al8Var.j;
                        int i4 = al8Var.k;
                        nlc nlcVar = al8Var.l;
                        qw6 qw6Var = al8Var.m;
                        float f = al8Var.n;
                        float f2 = al8Var.o;
                        int i5 = al8Var.p;
                        a00 a00Var = al8Var.q;
                        t53 t53Var = al8Var.r;
                        cg3 cg3Var = al8Var.s;
                        int i6 = al8Var.t;
                        boolean z2 = al8Var.u;
                        boolean z3 = al8Var.v;
                        int i7 = al8Var.w;
                        boolean z4 = al8Var.x;
                        boolean z5 = al8Var.y;
                        int i8 = al8Var.z;
                        int i9 = al8Var.A;
                        qw6 qw6Var2 = al8Var.B;
                        long j = al8Var.C;
                        long j2 = al8Var.D;
                        long j3 = al8Var.E;
                        k7c k7cVar = al8Var.F;
                        h7c h7cVar = al8Var.G;
                        y1f.p(exbVar.p() || bfaVar.a.b < exbVar.o());
                        h.s = new al8(k74Var, i, bfaVar, sk8Var, sk8Var2, i2, ek8Var, i3, z, nlcVar, exbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z2, z3, i7, i8, i9, z4, z5, qw6Var2, j, j2, j3, k7cVar, h7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.o(iw6Var);
                            break;
                        } catch (RemoteException e) {
                            bld.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void t(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    el8 el8Var = (el8) ((WeakReference) this.c).get();
                    if (el8Var != null) {
                        al8 al8Var = h.s;
                        k74 U = el8Var.U();
                        int i2 = al8Var.b;
                        bfa bfaVar = al8Var.c;
                        sk8 sk8Var = al8Var.d;
                        sk8 sk8Var2 = al8Var.e;
                        int i3 = al8Var.f;
                        ek8 ek8Var = al8Var.g;
                        int i4 = al8Var.h;
                        boolean z = al8Var.i;
                        exb exbVar = al8Var.j;
                        int i5 = al8Var.k;
                        nlc nlcVar = al8Var.l;
                        qw6 qw6Var = al8Var.m;
                        float f = al8Var.n;
                        float f2 = al8Var.o;
                        int i6 = al8Var.p;
                        a00 a00Var = al8Var.q;
                        t53 t53Var = al8Var.r;
                        cg3 cg3Var = al8Var.s;
                        int i7 = al8Var.t;
                        boolean z2 = al8Var.u;
                        boolean z3 = al8Var.v;
                        int i8 = al8Var.w;
                        boolean z4 = al8Var.y;
                        int i9 = al8Var.z;
                        qw6 qw6Var2 = al8Var.B;
                        long j = al8Var.C;
                        long j2 = al8Var.D;
                        long j3 = al8Var.E;
                        k7c k7cVar = al8Var.F;
                        h7c h7cVar = al8Var.G;
                        boolean z5 = false;
                        if (i == 3 && z3 && i9 == 0) {
                            z5 = true;
                        }
                        y1f.p(exbVar.p() || bfaVar.a.b < exbVar.o());
                        h.s = new al8(U, i2, bfaVar, sk8Var, sk8Var2, i3, ek8Var, i4, z, nlcVar, exbVar, i5, qw6Var, f, f2, a00Var, i6, t53Var, cg3Var, i7, z2, z3, i8, i9, i, z5, z4, qw6Var2, j, j2, j3, k7cVar, h7cVar);
                        h.c.a(true, true);
                        try {
                            k70 k70Var = h.h.l;
                            el8Var.U();
                            t17 t17Var = (t17) k70Var.e;
                            b17 b17Var = t17Var.j;
                            b17Var.t();
                            t17Var.q0(b17Var.t);
                            break;
                        } catch (RemoteException e) {
                            bld.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void v(boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((el8) ((WeakReference) this.c).get()) != null) {
                        al8 al8Var = h.s;
                        k74 k74Var = al8Var.a;
                        int i = al8Var.b;
                        bfa bfaVar = al8Var.c;
                        sk8 sk8Var = al8Var.d;
                        sk8 sk8Var2 = al8Var.e;
                        int i2 = al8Var.f;
                        ek8 ek8Var = al8Var.g;
                        int i3 = al8Var.h;
                        exb exbVar = al8Var.j;
                        int i4 = al8Var.k;
                        nlc nlcVar = al8Var.l;
                        qw6 qw6Var = al8Var.m;
                        float f = al8Var.n;
                        float f2 = al8Var.o;
                        int i5 = al8Var.p;
                        a00 a00Var = al8Var.q;
                        t53 t53Var = al8Var.r;
                        cg3 cg3Var = al8Var.s;
                        int i6 = al8Var.t;
                        boolean z2 = al8Var.u;
                        boolean z3 = al8Var.v;
                        int i7 = al8Var.w;
                        boolean z4 = al8Var.x;
                        boolean z5 = al8Var.y;
                        int i8 = al8Var.z;
                        int i9 = al8Var.A;
                        qw6 qw6Var2 = al8Var.B;
                        long j = al8Var.C;
                        long j2 = al8Var.D;
                        long j3 = al8Var.E;
                        k7c k7cVar = al8Var.F;
                        h7c h7cVar = al8Var.G;
                        y1f.p(exbVar.p() || bfaVar.a.b < exbVar.o());
                        h.s = new al8(k74Var, i, bfaVar, sk8Var, sk8Var2, i2, ek8Var, i3, z, nlcVar, exbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z2, z3, i7, i8, i9, z4, z5, qw6Var2, j, j2, j3, k7cVar, h7cVar);
                        h.c.a(true, true);
                        try {
                            h.h.l.s(z);
                            break;
                        } catch (RemoteException e) {
                            bld.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void x(t53 t53Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((el8) ((WeakReference) this.c).get()) != null) {
                        al8 al8Var = h.s;
                        k74 k74Var = al8Var.a;
                        int i = al8Var.b;
                        bfa bfaVar = al8Var.c;
                        sk8 sk8Var = al8Var.d;
                        sk8 sk8Var2 = al8Var.e;
                        int i2 = al8Var.f;
                        ek8 ek8Var = al8Var.g;
                        int i3 = al8Var.h;
                        boolean z = al8Var.i;
                        exb exbVar = al8Var.j;
                        int i4 = al8Var.k;
                        nlc nlcVar = al8Var.l;
                        qw6 qw6Var = al8Var.m;
                        float f = al8Var.n;
                        float f2 = al8Var.o;
                        int i5 = al8Var.p;
                        a00 a00Var = al8Var.q;
                        cg3 cg3Var = al8Var.s;
                        int i6 = al8Var.t;
                        boolean z2 = al8Var.u;
                        boolean z3 = al8Var.v;
                        int i7 = al8Var.w;
                        boolean z4 = al8Var.x;
                        boolean z5 = al8Var.y;
                        int i8 = al8Var.z;
                        int i9 = al8Var.A;
                        qw6 qw6Var2 = al8Var.B;
                        long j = al8Var.C;
                        long j2 = al8Var.D;
                        long j3 = al8Var.E;
                        k7c k7cVar = al8Var.F;
                        h7c h7cVar = al8Var.G;
                        y1f.p(exbVar.p() || bfaVar.a.b < exbVar.o());
                        h.s = new al8(k74Var, i, bfaVar, sk8Var, sk8Var2, i2, ek8Var, i3, z, nlcVar, exbVar, i4, qw6Var, f, f2, a00Var, i5, t53Var, cg3Var, i6, z2, z3, i7, i8, i9, z4, z5, qw6Var2, j, j2, j3, k7cVar, h7cVar);
                        h.c.a(true, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // rk8
    public final void z(k7c k7cVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                b17 h = h();
                if (h != null) {
                    h.t();
                    if (((el8) ((WeakReference) this.c).get()) != null) {
                        h.s = h.s.a(k7cVar);
                        h.c.a(true, false);
                        h.d(new te6(k7cVar, (byte) 14));
                        break;
                    }
                }
                break;
        }
    }

    private final void h0() {
    }

    public or6(pr6 pr6Var, y74 y74Var) {
        this.c = pr6Var;
        this.b = y74Var;
    }

    private final void I(qk8 qk8Var) {
    }

    private final void N(boolean z) {
    }

    private final void O(boolean z) {
    }

    private final void Q(boolean z) {
    }

    private final void S(qw6 qw6Var) {
    }

    private final void T(gj7 gj7Var) {
    }

    private final void U(gj7 gj7Var) {
    }

    private final void W(ek8 ek8Var) {
    }

    private final void X(int i) {
    }

    private final void Y(int i) {
    }

    private final void Z(k74 k74Var) {
    }

    private final void a0(k74 k74Var) {
    }

    private final void b0(k74 k74Var) {
    }

    private final void e0(qw6 qw6Var) {
    }

    private final void f0(int i) {
    }

    private final void g0(int i) {
    }

    private final void i0(int i) {
    }

    private final void j(a00 a00Var) {
    }

    private final void j0(boolean z) {
    }

    private final void k(int i) {
    }

    private final void k0(boolean z) {
    }

    private final void l0(boolean z) {
    }

    private final void n(pk8 pk8Var) {
    }

    private final void o0(h7c h7cVar) {
    }

    private final void p0(k7c k7cVar) {
    }

    private final void q0(nlc nlcVar) {
    }

    private final void r0(float f) {
    }

    private final void s(t53 t53Var) {
    }

    private final void u(de9 de9Var) {
    }

    private final void w(de9 de9Var) {
    }

    private final void y(qk8 qk8Var) {
    }

    private final void R(int i, iw6 iw6Var) {
    }

    private final void V(int i, boolean z) {
    }

    private final void c0(int i, boolean z) {
    }

    private final void d0(int i, boolean z) {
    }

    private final void m0(int i, int i2) {
    }

    private final void n0(exb exbVar, int i) {
    }
}
