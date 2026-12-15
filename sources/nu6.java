// default package

import android.os.RemoteException;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nu6 implements so8 {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;

    public nu6(a47 a47Var, fp8 fp8Var) {
        this.b = new WeakReference(a47Var);
        this.c = new WeakReference(fp8Var);
    }

    @Override // so8
    public final void A(int i, to8 to8Var, to8 to8Var2) {
        bcc bccVar;
        boolean z;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ou6 ou6Var = (ou6) obj;
                if (i == 1) {
                    long j = ou6Var.c;
                    if (j != -9223372036854775807L) {
                        ou6Var.c(j, to8Var.f);
                    }
                    ou6Var.c = ((o94) this.b).k() ? to8Var2.f : -9223372036854775807L;
                    bm.r(ou6Var.e);
                    break;
                }
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    if (((fp8) ((WeakReference) obj).get()) != null) {
                        bp8 bp8Var = a.s;
                        a94 a94Var = bp8Var.a;
                        int i2 = bp8Var.b;
                        fja fjaVar = bp8Var.c;
                        fo8 fo8Var = bp8Var.g;
                        int i3 = bp8Var.h;
                        boolean z2 = bp8Var.i;
                        a2c a2cVar = bp8Var.j;
                        int i4 = bp8Var.k;
                        iqc iqcVar = bp8Var.l;
                        pz6 pz6Var = bp8Var.m;
                        float f = bp8Var.n;
                        float f2 = bp8Var.o;
                        int i5 = bp8Var.p;
                        y00 y00Var = bp8Var.q;
                        i73 i73Var = bp8Var.r;
                        rh3 rh3Var = bp8Var.s;
                        int i6 = bp8Var.t;
                        boolean z3 = bp8Var.u;
                        boolean z4 = bp8Var.v;
                        int i7 = bp8Var.w;
                        boolean z5 = bp8Var.x;
                        boolean z6 = bp8Var.y;
                        int i8 = bp8Var.z;
                        int i9 = bp8Var.A;
                        pz6 pz6Var2 = bp8Var.B;
                        long j2 = bp8Var.C;
                        long j3 = bp8Var.D;
                        long j4 = bp8Var.E;
                        ecc eccVar = bp8Var.F;
                        bcc bccVar2 = bp8Var.G;
                        try {
                            if (!a2cVar.p()) {
                                bccVar = bccVar2;
                                if (fjaVar.a.b >= a2cVar.o()) {
                                    z = false;
                                    a7f.p(z);
                                    a.s = new bp8(a94Var, i2, fjaVar, to8Var, to8Var2, i, fo8Var, i3, z2, iqcVar, a2cVar, i4, pz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, pz6Var2, j2, j3, j4, eccVar, bccVar);
                                    a.c.a(true, true);
                                    r47 r47Var = (r47) a.h.l.e;
                                    a47 a47Var = r47Var.j;
                                    a47Var.t();
                                    r47Var.q0(a47Var.t);
                                    break;
                                }
                            } else {
                                bccVar = bccVar2;
                            }
                            r47 r47Var2 = (r47) a.h.l.e;
                            a47 a47Var2 = r47Var2.j;
                            a47Var2.t();
                            r47Var2.q0(a47Var2.t);
                        } catch (RemoteException e) {
                            zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        z = true;
                        a7f.p(z);
                        a.s = new bp8(a94Var, i2, fjaVar, to8Var, to8Var2, i, fo8Var, i3, z2, iqcVar, a2cVar, i4, pz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z6, pz6Var2, j2, j3, j4, eccVar, bccVar);
                        a.c.a(true, true);
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void B(pz6 pz6Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    if (((fp8) ((WeakReference) this.c).get()) != null) {
                        bp8 bp8Var = a.s;
                        a94 a94Var = bp8Var.a;
                        int i = bp8Var.b;
                        fja fjaVar = bp8Var.c;
                        to8 to8Var = bp8Var.d;
                        to8 to8Var2 = bp8Var.e;
                        int i2 = bp8Var.f;
                        fo8 fo8Var = bp8Var.g;
                        int i3 = bp8Var.h;
                        boolean z = bp8Var.i;
                        a2c a2cVar = bp8Var.j;
                        int i4 = bp8Var.k;
                        iqc iqcVar = bp8Var.l;
                        pz6 pz6Var2 = bp8Var.m;
                        float f = bp8Var.n;
                        float f2 = bp8Var.o;
                        int i5 = bp8Var.p;
                        y00 y00Var = bp8Var.q;
                        i73 i73Var = bp8Var.r;
                        rh3 rh3Var = bp8Var.s;
                        int i6 = bp8Var.t;
                        boolean z2 = bp8Var.u;
                        boolean z3 = bp8Var.v;
                        int i7 = bp8Var.w;
                        boolean z4 = bp8Var.x;
                        boolean z5 = bp8Var.y;
                        int i8 = bp8Var.z;
                        int i9 = bp8Var.A;
                        long j = bp8Var.C;
                        long j2 = bp8Var.D;
                        long j3 = bp8Var.E;
                        ecc eccVar = bp8Var.F;
                        bcc bccVar = bp8Var.G;
                        a7f.p(a2cVar.p() || fjaVar.a.b < a2cVar.o());
                        a.s = new bp8(a94Var, i, fjaVar, to8Var, to8Var2, i2, fo8Var, i3, z, iqcVar, a2cVar, i4, pz6Var2, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, pz6Var, j, j2, j3, eccVar, bccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.v();
                            break;
                        } catch (RemoteException e) {
                            zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void C(pz6 pz6Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    bp8 bp8Var = a.s;
                    a94 a94Var = bp8Var.a;
                    int i = bp8Var.b;
                    fja fjaVar = bp8Var.c;
                    to8 to8Var = bp8Var.d;
                    to8 to8Var2 = bp8Var.e;
                    int i2 = bp8Var.f;
                    fo8 fo8Var = bp8Var.g;
                    int i3 = bp8Var.h;
                    boolean z = bp8Var.i;
                    a2c a2cVar = bp8Var.j;
                    int i4 = bp8Var.k;
                    iqc iqcVar = bp8Var.l;
                    float f = bp8Var.n;
                    float f2 = bp8Var.o;
                    int i5 = bp8Var.p;
                    y00 y00Var = bp8Var.q;
                    i73 i73Var = bp8Var.r;
                    rh3 rh3Var = bp8Var.s;
                    int i6 = bp8Var.t;
                    boolean z2 = bp8Var.u;
                    boolean z3 = bp8Var.v;
                    int i7 = bp8Var.w;
                    boolean z4 = bp8Var.x;
                    boolean z5 = bp8Var.y;
                    int i8 = bp8Var.z;
                    int i9 = bp8Var.A;
                    pz6 pz6Var2 = bp8Var.B;
                    long j = bp8Var.C;
                    long j2 = bp8Var.D;
                    long j3 = bp8Var.E;
                    ecc eccVar = bp8Var.F;
                    bcc bccVar = bp8Var.G;
                    a7f.p(a2cVar.p() || fjaVar.a.b < a2cVar.o());
                    a.s = new bp8(a94Var, i, fjaVar, to8Var, to8Var2, i2, fo8Var, i3, z, iqcVar, a2cVar, i4, pz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, pz6Var2, j, j2, j3, eccVar, bccVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.q(pz6Var);
                        break;
                    } catch (RemoteException e) {
                        zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void D(a2c a2cVar, int i) {
        bcc bccVar;
        boolean z;
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    fp8 fp8Var = (fp8) ((WeakReference) this.c).get();
                    if (fp8Var != null) {
                        fja R0 = fp8Var.R0();
                        if (i == 0 && a.s.j.p()) {
                            bp8 bp8Var = a.s;
                            a94 a94Var = bp8Var.a;
                            int i2 = bp8Var.b;
                            fja fjaVar = bp8Var.c;
                            int i3 = bp8Var.f;
                            fo8 fo8Var = bp8Var.g;
                            int i4 = bp8Var.h;
                            boolean z2 = bp8Var.i;
                            a2c a2cVar2 = bp8Var.j;
                            int i5 = bp8Var.k;
                            iqc iqcVar = bp8Var.l;
                            pz6 pz6Var = bp8Var.m;
                            float f = bp8Var.n;
                            float f2 = bp8Var.o;
                            int i6 = bp8Var.p;
                            y00 y00Var = bp8Var.q;
                            i73 i73Var = bp8Var.r;
                            rh3 rh3Var = bp8Var.s;
                            int i7 = bp8Var.t;
                            boolean z3 = bp8Var.u;
                            boolean z4 = bp8Var.v;
                            int i8 = bp8Var.w;
                            boolean z5 = bp8Var.x;
                            boolean z6 = bp8Var.y;
                            int i9 = bp8Var.z;
                            int i10 = bp8Var.A;
                            pz6 pz6Var2 = bp8Var.B;
                            long j = bp8Var.C;
                            long j2 = bp8Var.D;
                            long j3 = bp8Var.E;
                            ecc eccVar = bp8Var.F;
                            bcc bccVar2 = bp8Var.G;
                            to8 to8Var = bp8Var.e;
                            to8 to8Var2 = R0.a;
                            if (a2cVar2.p()) {
                                bccVar = bccVar2;
                            } else {
                                bccVar = bccVar2;
                                if (fjaVar.a.b >= a2cVar2.o()) {
                                    z = false;
                                    a7f.p(z);
                                    a.s = new bp8(a94Var, i2, fjaVar, to8Var, to8Var2, i3, fo8Var, i4, z2, iqcVar, a2cVar2, i5, pz6Var, f, f2, y00Var, i6, i73Var, rh3Var, i7, z3, z4, i8, i9, i10, z5, z6, pz6Var2, j, j2, j3, eccVar, bccVar);
                                }
                            }
                            z = true;
                            a7f.p(z);
                            a.s = new bp8(a94Var, i2, fjaVar, to8Var, to8Var2, i3, fo8Var, i4, z2, iqcVar, a2cVar2, i5, pz6Var, f, f2, y00Var, i6, i73Var, rh3Var, i7, z3, z4, i8, i9, i10, z5, z6, pz6Var2, j, j2, j3, eccVar, bccVar);
                        }
                        a.s = a.s.c(a2cVar, R0, i);
                        a.c.a(false, true);
                        try {
                            a.h.l.t(a2cVar);
                            break;
                        } catch (RemoteException e) {
                            zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void E(a94 a94Var) {
        byte b = this.a;
    }

    @Override // so8
    public final void F(a94 a94Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    if (((fp8) ((WeakReference) this.c).get()) != null) {
                        bp8 bp8Var = a.s;
                        int i = bp8Var.b;
                        fja fjaVar = bp8Var.c;
                        to8 to8Var = bp8Var.d;
                        to8 to8Var2 = bp8Var.e;
                        int i2 = bp8Var.f;
                        fo8 fo8Var = bp8Var.g;
                        int i3 = bp8Var.h;
                        boolean z = bp8Var.i;
                        a2c a2cVar = bp8Var.j;
                        int i4 = bp8Var.k;
                        iqc iqcVar = bp8Var.l;
                        pz6 pz6Var = bp8Var.m;
                        float f = bp8Var.n;
                        float f2 = bp8Var.o;
                        int i5 = bp8Var.p;
                        y00 y00Var = bp8Var.q;
                        i73 i73Var = bp8Var.r;
                        rh3 rh3Var = bp8Var.s;
                        int i6 = bp8Var.t;
                        boolean z2 = bp8Var.u;
                        boolean z3 = bp8Var.v;
                        int i7 = bp8Var.w;
                        boolean z4 = bp8Var.x;
                        boolean z5 = bp8Var.y;
                        int i8 = bp8Var.z;
                        int i9 = bp8Var.A;
                        pz6 pz6Var2 = bp8Var.B;
                        long j = bp8Var.C;
                        long j2 = bp8Var.D;
                        long j3 = bp8Var.E;
                        ecc eccVar = bp8Var.F;
                        bcc bccVar = bp8Var.G;
                        a7f.p(a2cVar.p() || fjaVar.a.b < a2cVar.o());
                        a.s = new bp8(a94Var, i, fjaVar, to8Var, to8Var2, i2, fo8Var, i3, z, iqcVar, a2cVar, i4, pz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, pz6Var2, j, j2, j3, eccVar, bccVar);
                        a.c.a(true, true);
                        try {
                            r47 r47Var = (r47) a.h.l.e;
                            a47 a47Var = r47Var.j;
                            a47Var.t();
                            r47Var.q0(a47Var.t);
                            break;
                        } catch (RemoteException e) {
                            zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void G(fi9 fi9Var) {
        byte b = this.a;
    }

    @Override // so8
    public final void H(int i, boolean z) {
        byte b = this.a;
    }

    @Override // so8
    public final void J(fo8 fo8Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    if (((fp8) ((WeakReference) this.c).get()) != null) {
                        bp8 bp8Var = a.s;
                        a94 a94Var = bp8Var.a;
                        int i = bp8Var.b;
                        fja fjaVar = bp8Var.c;
                        to8 to8Var = bp8Var.d;
                        to8 to8Var2 = bp8Var.e;
                        int i2 = bp8Var.f;
                        int i3 = bp8Var.h;
                        boolean z = bp8Var.i;
                        a2c a2cVar = bp8Var.j;
                        int i4 = bp8Var.k;
                        iqc iqcVar = bp8Var.l;
                        pz6 pz6Var = bp8Var.m;
                        float f = bp8Var.n;
                        float f2 = bp8Var.o;
                        int i5 = bp8Var.p;
                        y00 y00Var = bp8Var.q;
                        i73 i73Var = bp8Var.r;
                        rh3 rh3Var = bp8Var.s;
                        int i6 = bp8Var.t;
                        boolean z2 = bp8Var.u;
                        boolean z3 = bp8Var.v;
                        int i7 = bp8Var.w;
                        boolean z4 = bp8Var.x;
                        boolean z5 = bp8Var.y;
                        int i8 = bp8Var.z;
                        int i9 = bp8Var.A;
                        pz6 pz6Var2 = bp8Var.B;
                        long j = bp8Var.C;
                        long j2 = bp8Var.D;
                        long j3 = bp8Var.E;
                        ecc eccVar = bp8Var.F;
                        bcc bccVar = bp8Var.G;
                        a7f.p(a2cVar.p() || fjaVar.a.b < a2cVar.o());
                        a.s = new bp8(a94Var, i, fjaVar, to8Var, to8Var2, i2, fo8Var, i3, z, iqcVar, a2cVar, i4, pz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, pz6Var2, j, j2, j3, eccVar, bccVar);
                        a.c.a(true, true);
                        try {
                            r47 r47Var = (r47) a.h.l.e;
                            a47 a47Var = r47Var.j;
                            a47Var.t();
                            r47Var.q0(a47Var.t);
                            break;
                        } catch (RemoteException e) {
                            zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void K(qo8 qo8Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    if (((fp8) ((WeakReference) this.c).get()) != null) {
                        a.f(qo8Var);
                        break;
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void L(hm7 hm7Var) {
        byte b = this.a;
    }

    @Override // so8
    public final void M(int i, int i2) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    if (((fp8) ((WeakReference) this.c).get()) != null) {
                        a.d(new vm0(i, i2, (byte) 3));
                        break;
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void P(boolean z) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                o94 o94Var = (o94) this.b;
                ou6 ou6Var = (ou6) obj;
                d86 d86Var = ou6Var.e;
                if (z) {
                    ou6Var.c = o94Var.n();
                } else {
                    long n = o94Var.n();
                    long j = ou6Var.c;
                    if (j != -9223372036854775807L && n > j) {
                        ou6Var.c(j, n);
                    }
                    ou6Var.c = -9223372036854775807L;
                }
                bm.r(d86Var);
                if (!z) {
                    bm.g3(d86Var, 60000L);
                    break;
                }
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    if (((fp8) ((WeakReference) obj).get()) != null) {
                        bp8 bp8Var = a.s;
                        a94 a94Var = bp8Var.a;
                        int i = bp8Var.b;
                        fja fjaVar = bp8Var.c;
                        to8 to8Var = bp8Var.d;
                        to8 to8Var2 = bp8Var.e;
                        int i2 = bp8Var.f;
                        fo8 fo8Var = bp8Var.g;
                        int i3 = bp8Var.h;
                        boolean z2 = bp8Var.i;
                        a2c a2cVar = bp8Var.j;
                        int i4 = bp8Var.k;
                        iqc iqcVar = bp8Var.l;
                        pz6 pz6Var = bp8Var.m;
                        float f = bp8Var.n;
                        float f2 = bp8Var.o;
                        int i5 = bp8Var.p;
                        y00 y00Var = bp8Var.q;
                        i73 i73Var = bp8Var.r;
                        rh3 rh3Var = bp8Var.s;
                        int i6 = bp8Var.t;
                        boolean z3 = bp8Var.u;
                        boolean z4 = bp8Var.v;
                        int i7 = bp8Var.w;
                        boolean z5 = bp8Var.y;
                        int i8 = bp8Var.z;
                        int i9 = bp8Var.A;
                        pz6 pz6Var2 = bp8Var.B;
                        long j2 = bp8Var.C;
                        long j3 = bp8Var.D;
                        long j4 = bp8Var.E;
                        ecc eccVar = bp8Var.F;
                        bcc bccVar = bp8Var.G;
                        a7f.p(a2cVar.p() || fjaVar.a.b < a2cVar.o());
                        a.s = new bp8(a94Var, i, fjaVar, to8Var, to8Var2, i2, fo8Var, i3, z2, iqcVar, a2cVar, i4, pz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z, z5, pz6Var2, j2, j3, j4, eccVar, bccVar);
                        a.c.a(true, true);
                        try {
                            r47 r47Var = (r47) a.h.l.e;
                            a47 a47Var = r47Var.j;
                            a47Var.t();
                            r47Var.q0(a47Var.t);
                        } catch (RemoteException e) {
                            zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        break;
                    }
                }
                break;
        }
    }

    public final a47 a() {
        return (a47) ((WeakReference) this.b).get();
    }

    @Override // so8
    public final void b(iqc iqcVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    bp8 bp8Var = a.s;
                    a94 a94Var = bp8Var.a;
                    int i = bp8Var.b;
                    fja fjaVar = bp8Var.c;
                    to8 to8Var = bp8Var.d;
                    to8 to8Var2 = bp8Var.e;
                    int i2 = bp8Var.f;
                    fo8 fo8Var = bp8Var.g;
                    int i3 = bp8Var.h;
                    boolean z = bp8Var.i;
                    a2c a2cVar = bp8Var.j;
                    int i4 = bp8Var.k;
                    pz6 pz6Var = bp8Var.m;
                    float f = bp8Var.n;
                    float f2 = bp8Var.o;
                    int i5 = bp8Var.p;
                    y00 y00Var = bp8Var.q;
                    i73 i73Var = bp8Var.r;
                    rh3 rh3Var = bp8Var.s;
                    int i6 = bp8Var.t;
                    boolean z2 = bp8Var.u;
                    boolean z3 = bp8Var.v;
                    int i7 = bp8Var.w;
                    boolean z4 = bp8Var.x;
                    boolean z5 = bp8Var.y;
                    int i8 = bp8Var.z;
                    int i9 = bp8Var.A;
                    pz6 pz6Var2 = bp8Var.B;
                    long j = bp8Var.C;
                    long j2 = bp8Var.D;
                    long j3 = bp8Var.E;
                    ecc eccVar = bp8Var.F;
                    bcc bccVar = bp8Var.G;
                    a7f.p(a2cVar.p() || fjaVar.a.b < a2cVar.o());
                    a.s = new bp8(a94Var, i, fjaVar, to8Var, to8Var2, i2, fo8Var, i3, z, iqcVar, a2cVar, i4, pz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, pz6Var2, j, j2, j3, eccVar, bccVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        break;
                    } catch (RemoteException e) {
                        zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void c(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    if (((fp8) ((WeakReference) this.c).get()) != null) {
                        bp8 bp8Var = a.s;
                        a.s = bp8Var.b(bp8Var.w, i, bp8Var.v);
                        a.c.a(true, true);
                        try {
                            r47 r47Var = (r47) a.h.l.e;
                            a47 a47Var = r47Var.j;
                            a47Var.t();
                            r47Var.q0(a47Var.t);
                            break;
                        } catch (RemoteException e) {
                            zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void d(ro8 ro8Var) {
        byte b = this.a;
    }

    @Override // so8
    public final void e(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    if (((fp8) ((WeakReference) this.c).get()) != null) {
                        bp8 bp8Var = a.s;
                        a94 a94Var = bp8Var.a;
                        int i2 = bp8Var.b;
                        fja fjaVar = bp8Var.c;
                        to8 to8Var = bp8Var.d;
                        to8 to8Var2 = bp8Var.e;
                        int i3 = bp8Var.f;
                        fo8 fo8Var = bp8Var.g;
                        int i4 = bp8Var.h;
                        boolean z = bp8Var.i;
                        a2c a2cVar = bp8Var.j;
                        int i5 = bp8Var.k;
                        iqc iqcVar = bp8Var.l;
                        pz6 pz6Var = bp8Var.m;
                        float f = bp8Var.n;
                        float f2 = bp8Var.o;
                        y00 y00Var = bp8Var.q;
                        i73 i73Var = bp8Var.r;
                        rh3 rh3Var = bp8Var.s;
                        int i6 = bp8Var.t;
                        boolean z2 = bp8Var.u;
                        boolean z3 = bp8Var.v;
                        int i7 = bp8Var.w;
                        boolean z4 = bp8Var.x;
                        boolean z5 = bp8Var.y;
                        int i8 = bp8Var.z;
                        int i9 = bp8Var.A;
                        pz6 pz6Var2 = bp8Var.B;
                        long j = bp8Var.C;
                        long j2 = bp8Var.D;
                        long j3 = bp8Var.E;
                        ecc eccVar = bp8Var.F;
                        bcc bccVar = bp8Var.G;
                        a7f.p(a2cVar.p() || fjaVar.a.b < a2cVar.o());
                        a.s = new bp8(a94Var, i2, fjaVar, to8Var, to8Var2, i3, fo8Var, i4, z, iqcVar, a2cVar, i5, pz6Var, f, f2, y00Var, i, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, pz6Var2, j, j2, j3, eccVar, bccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                            break;
                        } catch (RemoteException e) {
                            zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void f(boolean z) {
        byte b = this.a;
    }

    @Override // so8
    public final void g(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    if (((fp8) ((WeakReference) this.c).get()) != null) {
                        bp8 bp8Var = a.s;
                        a94 a94Var = bp8Var.a;
                        int i2 = bp8Var.b;
                        fja fjaVar = bp8Var.c;
                        to8 to8Var = bp8Var.d;
                        to8 to8Var2 = bp8Var.e;
                        int i3 = bp8Var.f;
                        fo8 fo8Var = bp8Var.g;
                        boolean z = bp8Var.i;
                        a2c a2cVar = bp8Var.j;
                        int i4 = bp8Var.k;
                        iqc iqcVar = bp8Var.l;
                        pz6 pz6Var = bp8Var.m;
                        float f = bp8Var.n;
                        float f2 = bp8Var.o;
                        int i5 = bp8Var.p;
                        y00 y00Var = bp8Var.q;
                        i73 i73Var = bp8Var.r;
                        rh3 rh3Var = bp8Var.s;
                        int i6 = bp8Var.t;
                        boolean z2 = bp8Var.u;
                        boolean z3 = bp8Var.v;
                        int i7 = bp8Var.w;
                        boolean z4 = bp8Var.x;
                        boolean z5 = bp8Var.y;
                        int i8 = bp8Var.z;
                        int i9 = bp8Var.A;
                        pz6 pz6Var2 = bp8Var.B;
                        long j = bp8Var.C;
                        long j2 = bp8Var.D;
                        long j3 = bp8Var.E;
                        ecc eccVar = bp8Var.F;
                        bcc bccVar = bp8Var.G;
                        a7f.p(a2cVar.p() || fjaVar.a.b < a2cVar.o());
                        a.s = new bp8(a94Var, i2, fjaVar, to8Var, to8Var2, i3, fo8Var, i, z, iqcVar, a2cVar, i4, pz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, pz6Var2, j, j2, j3, eccVar, bccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.r(i);
                            break;
                        } catch (RemoteException e) {
                            zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void h(int i) {
        byte b = this.a;
    }

    @Override // so8
    public final void j(boolean z) {
        byte b = this.a;
    }

    @Override // so8
    public final void l(y00 y00Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    if (((fp8) ((WeakReference) this.c).get()) != null) {
                        bp8 bp8Var = a.s;
                        a94 a94Var = bp8Var.a;
                        int i = bp8Var.b;
                        fja fjaVar = bp8Var.c;
                        to8 to8Var = bp8Var.d;
                        to8 to8Var2 = bp8Var.e;
                        int i2 = bp8Var.f;
                        fo8 fo8Var = bp8Var.g;
                        int i3 = bp8Var.h;
                        boolean z = bp8Var.i;
                        a2c a2cVar = bp8Var.j;
                        int i4 = bp8Var.k;
                        iqc iqcVar = bp8Var.l;
                        pz6 pz6Var = bp8Var.m;
                        float f = bp8Var.n;
                        float f2 = bp8Var.o;
                        int i5 = bp8Var.p;
                        i73 i73Var = bp8Var.r;
                        rh3 rh3Var = bp8Var.s;
                        int i6 = bp8Var.t;
                        boolean z2 = bp8Var.u;
                        boolean z3 = bp8Var.v;
                        int i7 = bp8Var.w;
                        boolean z4 = bp8Var.x;
                        boolean z5 = bp8Var.y;
                        int i8 = bp8Var.z;
                        int i9 = bp8Var.A;
                        pz6 pz6Var2 = bp8Var.B;
                        long j = bp8Var.C;
                        long j2 = bp8Var.D;
                        long j3 = bp8Var.E;
                        ecc eccVar = bp8Var.F;
                        bcc bccVar = bp8Var.G;
                        a7f.p(a2cVar.p() || fjaVar.a.b < a2cVar.o());
                        a.s = new bp8(a94Var, i, fjaVar, to8Var, to8Var2, i2, fo8Var, i3, z, iqcVar, a2cVar, i4, pz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, pz6Var2, j, j2, j3, eccVar, bccVar);
                        a.c.a(true, true);
                        try {
                            r47 r47Var = (r47) a.h.l.e;
                            a47 a47Var = r47Var.j;
                            a47Var.t();
                            a47Var.t.H().getClass();
                            ((h37) r47Var.p.b).a.setPlaybackToLocal(y00Var.b());
                            break;
                        } catch (RemoteException e) {
                            zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void m(bcc bccVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    if (((fp8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.d(bccVar);
                        a.c.a(true, true);
                        a.d(new ei6(bccVar, (byte) 17));
                        break;
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void o(boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    if (((fp8) ((WeakReference) this.c).get()) != null) {
                        bp8 bp8Var = a.s;
                        a94 a94Var = bp8Var.a;
                        int i = bp8Var.b;
                        fja fjaVar = bp8Var.c;
                        to8 to8Var = bp8Var.d;
                        to8 to8Var2 = bp8Var.e;
                        int i2 = bp8Var.f;
                        fo8 fo8Var = bp8Var.g;
                        int i3 = bp8Var.h;
                        boolean z2 = bp8Var.i;
                        a2c a2cVar = bp8Var.j;
                        int i4 = bp8Var.k;
                        iqc iqcVar = bp8Var.l;
                        pz6 pz6Var = bp8Var.m;
                        float f = bp8Var.n;
                        float f2 = bp8Var.o;
                        int i5 = bp8Var.p;
                        y00 y00Var = bp8Var.q;
                        i73 i73Var = bp8Var.r;
                        rh3 rh3Var = bp8Var.s;
                        int i6 = bp8Var.t;
                        boolean z3 = bp8Var.u;
                        boolean z4 = bp8Var.v;
                        int i7 = bp8Var.w;
                        boolean z5 = bp8Var.x;
                        int i8 = bp8Var.z;
                        int i9 = bp8Var.A;
                        pz6 pz6Var2 = bp8Var.B;
                        long j = bp8Var.C;
                        long j2 = bp8Var.D;
                        long j3 = bp8Var.E;
                        ecc eccVar = bp8Var.F;
                        bcc bccVar = bp8Var.G;
                        a7f.p(a2cVar.p() || fjaVar.a.b < a2cVar.o());
                        a.s = new bp8(a94Var, i, fjaVar, to8Var, to8Var2, i2, fo8Var, i3, z2, iqcVar, a2cVar, i4, pz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z3, z4, i7, i8, i9, z5, z, pz6Var2, j, j2, j3, eccVar, bccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.getClass();
                        } catch (RemoteException e) {
                            zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                        a.r();
                        break;
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void onRenderedFirstFrame() {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    s37 s37Var = a.g.b;
                    wu5 L = s37Var.L();
                    for (int i = 0; i < L.size(); i++) {
                        x27 x27Var = (x27) L.get(i);
                        s37Var.y0();
                        a.c(x27Var, new ei6((byte) 16));
                    }
                    break;
                }
                break;
        }
    }

    @Override // so8
    public final void p(int i, boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    if (((fp8) ((WeakReference) this.c).get()) != null) {
                        bp8 bp8Var = a.s;
                        a.s = bp8Var.b(i, bp8Var.z, z);
                        a.c.a(true, true);
                        try {
                            r47 r47Var = (r47) a.h.l.e;
                            a47 a47Var = r47Var.j;
                            a47Var.t();
                            r47Var.q0(a47Var.t);
                            break;
                        } catch (RemoteException e) {
                            zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void q(float f) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    bp8 bp8Var = a.s;
                    a94 a94Var = bp8Var.a;
                    int i = bp8Var.b;
                    fja fjaVar = bp8Var.c;
                    to8 to8Var = bp8Var.d;
                    to8 to8Var2 = bp8Var.e;
                    int i2 = bp8Var.f;
                    fo8 fo8Var = bp8Var.g;
                    int i3 = bp8Var.h;
                    boolean z = bp8Var.i;
                    a2c a2cVar = bp8Var.j;
                    int i4 = bp8Var.k;
                    iqc iqcVar = bp8Var.l;
                    pz6 pz6Var = bp8Var.m;
                    float f2 = bp8Var.n;
                    int i5 = bp8Var.p;
                    y00 y00Var = bp8Var.q;
                    i73 i73Var = bp8Var.r;
                    rh3 rh3Var = bp8Var.s;
                    int i6 = bp8Var.t;
                    boolean z2 = bp8Var.u;
                    boolean z3 = bp8Var.v;
                    int i7 = bp8Var.w;
                    boolean z4 = bp8Var.x;
                    boolean z5 = bp8Var.y;
                    int i8 = bp8Var.z;
                    int i9 = bp8Var.A;
                    pz6 pz6Var2 = bp8Var.B;
                    long j = bp8Var.C;
                    long j2 = bp8Var.D;
                    long j3 = bp8Var.E;
                    ecc eccVar = bp8Var.F;
                    bcc bccVar = bp8Var.G;
                    if (f != 0.0f) {
                        f2 = f;
                    }
                    a7f.p(a2cVar.p() || fjaVar.a.b < a2cVar.o());
                    a.s = new bp8(a94Var, i, fjaVar, to8Var, to8Var2, i2, fo8Var, i3, z, iqcVar, a2cVar, i4, pz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, pz6Var2, j, j2, j3, eccVar, bccVar);
                    a.c.a(true, true);
                    try {
                        a.h.l.getClass();
                        break;
                    } catch (RemoteException e) {
                        zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void r(int i, hz6 hz6Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    if (((fp8) ((WeakReference) this.c).get()) != null) {
                        bp8 bp8Var = a.s;
                        a94 a94Var = bp8Var.a;
                        fja fjaVar = bp8Var.c;
                        to8 to8Var = bp8Var.d;
                        to8 to8Var2 = bp8Var.e;
                        int i2 = bp8Var.f;
                        fo8 fo8Var = bp8Var.g;
                        int i3 = bp8Var.h;
                        boolean z = bp8Var.i;
                        a2c a2cVar = bp8Var.j;
                        int i4 = bp8Var.k;
                        iqc iqcVar = bp8Var.l;
                        pz6 pz6Var = bp8Var.m;
                        float f = bp8Var.n;
                        float f2 = bp8Var.o;
                        int i5 = bp8Var.p;
                        y00 y00Var = bp8Var.q;
                        i73 i73Var = bp8Var.r;
                        rh3 rh3Var = bp8Var.s;
                        int i6 = bp8Var.t;
                        boolean z2 = bp8Var.u;
                        boolean z3 = bp8Var.v;
                        int i7 = bp8Var.w;
                        boolean z4 = bp8Var.x;
                        boolean z5 = bp8Var.y;
                        int i8 = bp8Var.z;
                        int i9 = bp8Var.A;
                        pz6 pz6Var2 = bp8Var.B;
                        long j = bp8Var.C;
                        long j2 = bp8Var.D;
                        long j3 = bp8Var.E;
                        ecc eccVar = bp8Var.F;
                        bcc bccVar = bp8Var.G;
                        a7f.p(a2cVar.p() || fjaVar.a.b < a2cVar.o());
                        a.s = new bp8(a94Var, i, fjaVar, to8Var, to8Var2, i2, fo8Var, i3, z, iqcVar, a2cVar, i4, pz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, pz6Var2, j, j2, j3, eccVar, bccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.o(hz6Var);
                            break;
                        } catch (RemoteException e) {
                            zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void t(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    fp8 fp8Var = (fp8) ((WeakReference) this.c).get();
                    if (fp8Var != null) {
                        bp8 bp8Var = a.s;
                        a94 U = fp8Var.U();
                        int i2 = bp8Var.b;
                        fja fjaVar = bp8Var.c;
                        to8 to8Var = bp8Var.d;
                        to8 to8Var2 = bp8Var.e;
                        int i3 = bp8Var.f;
                        fo8 fo8Var = bp8Var.g;
                        int i4 = bp8Var.h;
                        boolean z = bp8Var.i;
                        a2c a2cVar = bp8Var.j;
                        int i5 = bp8Var.k;
                        iqc iqcVar = bp8Var.l;
                        pz6 pz6Var = bp8Var.m;
                        float f = bp8Var.n;
                        float f2 = bp8Var.o;
                        int i6 = bp8Var.p;
                        y00 y00Var = bp8Var.q;
                        i73 i73Var = bp8Var.r;
                        rh3 rh3Var = bp8Var.s;
                        int i7 = bp8Var.t;
                        boolean z2 = bp8Var.u;
                        boolean z3 = bp8Var.v;
                        int i8 = bp8Var.w;
                        boolean z4 = bp8Var.y;
                        int i9 = bp8Var.z;
                        pz6 pz6Var2 = bp8Var.B;
                        long j = bp8Var.C;
                        long j2 = bp8Var.D;
                        long j3 = bp8Var.E;
                        ecc eccVar = bp8Var.F;
                        bcc bccVar = bp8Var.G;
                        boolean z5 = false;
                        if (i == 3 && z3 && i9 == 0) {
                            z5 = true;
                        }
                        a7f.p(a2cVar.p() || fjaVar.a.b < a2cVar.o());
                        a.s = new bp8(U, i2, fjaVar, to8Var, to8Var2, i3, fo8Var, i4, z, iqcVar, a2cVar, i5, pz6Var, f, f2, y00Var, i6, i73Var, rh3Var, i7, z2, z3, i8, i9, i, z5, z4, pz6Var2, j, j2, j3, eccVar, bccVar);
                        a.c.a(true, true);
                        try {
                            j80 j80Var = a.h.l;
                            fp8Var.U();
                            r47 r47Var = (r47) j80Var.e;
                            a47 a47Var = r47Var.j;
                            a47Var.t();
                            r47Var.q0(a47Var.t);
                            break;
                        } catch (RemoteException e) {
                            zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void v(boolean z) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    if (((fp8) ((WeakReference) this.c).get()) != null) {
                        bp8 bp8Var = a.s;
                        a94 a94Var = bp8Var.a;
                        int i = bp8Var.b;
                        fja fjaVar = bp8Var.c;
                        to8 to8Var = bp8Var.d;
                        to8 to8Var2 = bp8Var.e;
                        int i2 = bp8Var.f;
                        fo8 fo8Var = bp8Var.g;
                        int i3 = bp8Var.h;
                        a2c a2cVar = bp8Var.j;
                        int i4 = bp8Var.k;
                        iqc iqcVar = bp8Var.l;
                        pz6 pz6Var = bp8Var.m;
                        float f = bp8Var.n;
                        float f2 = bp8Var.o;
                        int i5 = bp8Var.p;
                        y00 y00Var = bp8Var.q;
                        i73 i73Var = bp8Var.r;
                        rh3 rh3Var = bp8Var.s;
                        int i6 = bp8Var.t;
                        boolean z2 = bp8Var.u;
                        boolean z3 = bp8Var.v;
                        int i7 = bp8Var.w;
                        boolean z4 = bp8Var.x;
                        boolean z5 = bp8Var.y;
                        int i8 = bp8Var.z;
                        int i9 = bp8Var.A;
                        pz6 pz6Var2 = bp8Var.B;
                        long j = bp8Var.C;
                        long j2 = bp8Var.D;
                        long j3 = bp8Var.E;
                        ecc eccVar = bp8Var.F;
                        bcc bccVar = bp8Var.G;
                        a7f.p(a2cVar.p() || fjaVar.a.b < a2cVar.o());
                        a.s = new bp8(a94Var, i, fjaVar, to8Var, to8Var2, i2, fo8Var, i3, z, iqcVar, a2cVar, i4, pz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, pz6Var2, j, j2, j3, eccVar, bccVar);
                        a.c.a(true, true);
                        try {
                            a.h.l.s(z);
                            break;
                        } catch (RemoteException e) {
                            zpd.d("MediaSessionImpl", "Exception in using media1 API", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void x(i73 i73Var) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    if (((fp8) ((WeakReference) this.c).get()) != null) {
                        bp8 bp8Var = a.s;
                        a94 a94Var = bp8Var.a;
                        int i = bp8Var.b;
                        fja fjaVar = bp8Var.c;
                        to8 to8Var = bp8Var.d;
                        to8 to8Var2 = bp8Var.e;
                        int i2 = bp8Var.f;
                        fo8 fo8Var = bp8Var.g;
                        int i3 = bp8Var.h;
                        boolean z = bp8Var.i;
                        a2c a2cVar = bp8Var.j;
                        int i4 = bp8Var.k;
                        iqc iqcVar = bp8Var.l;
                        pz6 pz6Var = bp8Var.m;
                        float f = bp8Var.n;
                        float f2 = bp8Var.o;
                        int i5 = bp8Var.p;
                        y00 y00Var = bp8Var.q;
                        rh3 rh3Var = bp8Var.s;
                        int i6 = bp8Var.t;
                        boolean z2 = bp8Var.u;
                        boolean z3 = bp8Var.v;
                        int i7 = bp8Var.w;
                        boolean z4 = bp8Var.x;
                        boolean z5 = bp8Var.y;
                        int i8 = bp8Var.z;
                        int i9 = bp8Var.A;
                        pz6 pz6Var2 = bp8Var.B;
                        long j = bp8Var.C;
                        long j2 = bp8Var.D;
                        long j3 = bp8Var.E;
                        ecc eccVar = bp8Var.F;
                        bcc bccVar = bp8Var.G;
                        a7f.p(a2cVar.p() || fjaVar.a.b < a2cVar.o());
                        a.s = new bp8(a94Var, i, fjaVar, to8Var, to8Var2, i2, fo8Var, i3, z, iqcVar, a2cVar, i4, pz6Var, f, f2, y00Var, i5, i73Var, rh3Var, i6, z2, z3, i7, i8, i9, z4, z5, pz6Var2, j, j2, j3, eccVar, bccVar);
                        a.c.a(true, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // so8
    public final void z(ecc eccVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                a47 a = a();
                if (a != null) {
                    a.t();
                    if (((fp8) ((WeakReference) this.c).get()) != null) {
                        a.s = a.s.a(eccVar);
                        a.c.a(true, false);
                        a.d(new ei6(eccVar, (byte) 15));
                        break;
                    }
                }
                break;
        }
    }

    private final void h0() {
    }

    public nu6(ou6 ou6Var, o94 o94Var) {
        this.c = ou6Var;
        this.b = o94Var;
    }

    private final void I(ro8 ro8Var) {
    }

    private final void N(boolean z) {
    }

    private final void O(boolean z) {
    }

    private final void Q(boolean z) {
    }

    private final void S(pz6 pz6Var) {
    }

    private final void T(hm7 hm7Var) {
    }

    private final void U(hm7 hm7Var) {
    }

    private final void W(fo8 fo8Var) {
    }

    private final void X(int i) {
    }

    private final void Y(int i) {
    }

    private final void Z(a94 a94Var) {
    }

    private final void a0(a94 a94Var) {
    }

    private final void b0(a94 a94Var) {
    }

    private final void e0(pz6 pz6Var) {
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

    private final void n(qo8 qo8Var) {
    }

    private final void o0(bcc bccVar) {
    }

    private final void p0(ecc eccVar) {
    }

    private final void q0(iqc iqcVar) {
    }

    private final void r0(float f) {
    }

    private final void s(i73 i73Var) {
    }

    private final void u(fi9 fi9Var) {
    }

    private final void w(fi9 fi9Var) {
    }

    private final void y(ro8 ro8Var) {
    }

    private final void R(int i, hz6 hz6Var) {
    }

    private final void V(int i, boolean z) {
    }

    private final void c0(int i, boolean z) {
    }

    private final void d0(int i, boolean z) {
    }

    private final void m0(int i, int i2) {
    }

    private final void n0(a2c a2cVar, int i) {
    }
}
