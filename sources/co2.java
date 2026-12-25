// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class co2 extends dqd {
    public final boolean l;
    public final ArrayList m;
    public final kbc n;
    public s57 o;
    public ao2 p;
    public bo2 q;
    public long r;
    public long s;

    public co2(ba4 ba4Var) {
        super((nj0) ba4Var.d);
        this.o = new s57((r57) ba4Var.e);
        this.l = ba4Var.b;
        this.m = new ArrayList();
        this.n = new kbc();
    }

    @Override // dqd
    public final void A(lbc lbcVar) {
        if (this.q != null) {
            return;
        }
        C(lbcVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058 A[LOOP:1: B:33:0x0056->B:34:0x0058, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(lbc lbcVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        kbc kbcVar = this.n;
        lbcVar.n(0, kbcVar);
        long j4 = kbcVar.o;
        ArrayList arrayList = this.m;
        long j5 = Long.MIN_VALUE;
        if (arrayList.isEmpty() || this.p == null || this.o.e) {
            s57 s57Var = this.o;
            j = s57Var.b;
            long j6 = s57Var.d;
            if (s57Var.f) {
                long j7 = kbcVar.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.r = j4 + j;
                    this.s = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        ((zn2) arrayList.get(i)).c(this.r, this.s);
                    }
                    j5 = j3;
                }
            }
            j2 = Long.MIN_VALUE;
            j3 = j6;
            this.r = j4 + j;
            this.s = j6 != j2 ? j2 : j4 + j3;
            size = arrayList.size();
            while (i < size) {
            }
            j5 = j3;
        } else {
            j = this.r - j4;
            long j8 = this.s;
            if (j8 != Long.MIN_VALUE) {
                j5 = j8 - j4;
            }
        }
        try {
            ao2 ao2Var = new ao2(lbcVar, j, j5, this.o.h);
            this.p = ao2Var;
            n(ao2Var);
        } catch (bo2 e) {
            this.q = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((zn2) arrayList.get(i2)).w = this.q;
            }
        }
    }

    @Override // dqd, nj0
    public final boolean a(d67 d67Var) {
        nj0 nj0Var = this.k;
        if (nj0Var.a(d67Var)) {
            return this.l || nj0Var.i().e.equals(d67Var.e);
        }
        return false;
    }

    @Override // nj0
    public final u67 c(qc7 qc7Var, z63 z63Var, long j) {
        zn2 zn2Var = new zn2(this.k.c(qc7Var, z63Var, j), !this.o.g, this.r, this.s, this.l);
        this.m.add(zn2Var);
        return zn2Var;
    }

    @Override // yv2, nj0
    public final void k() {
        bo2 bo2Var = this.q;
        if (bo2Var != null) {
            throw bo2Var;
        }
        super.k();
    }

    @Override // nj0
    public final void o(u67 u67Var) {
        ArrayList arrayList = this.m;
        tjf.q(arrayList.remove(u67Var));
        this.k.o(((zn2) u67Var).a);
        if (!arrayList.isEmpty() || this.o.e) {
            return;
        }
        ao2 ao2Var = this.p;
        ao2Var.getClass();
        C(ao2Var.e);
    }

    @Override // yv2, nj0
    public final void q() {
        super.q();
        this.q = null;
        this.p = null;
    }

    @Override // dqd, nj0
    public final void t(d67 d67Var) {
        ao2 ao2Var;
        ao2 ao2Var2;
        boolean z = this.l;
        if (z) {
            s57 s57Var = this.o;
            this.o = d67Var.e;
            if (this.p != null) {
                ArrayList arrayList = this.m;
                if (!arrayList.isEmpty() && (ao2Var2 = this.p) != null && !this.o.e) {
                    long j = ao2Var2.e.m(0, this.n, 0L).k;
                    long j2 = s57Var.f ? -j : 0L;
                    s57 s57Var2 = this.o;
                    long j3 = s57Var2.f ? j : 0L;
                    long j4 = this.r;
                    long j5 = s57Var2.b;
                    long j6 = (((j2 + j3) + j5) - s57Var.b) + j4;
                    this.r = j6;
                    long j7 = s57Var2.d;
                    this.s = j7 != Long.MIN_VALUE ? (j6 + j7) - j5 : Long.MIN_VALUE;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((zn2) arrayList.get(i)).c(this.r, this.s);
                    }
                }
            }
        }
        ao2 ao2Var3 = this.p;
        super.t(d67Var);
        if (z && (ao2Var = this.p) != null && ao2Var == ao2Var3) {
            C(ao2Var.e);
        }
    }
}
