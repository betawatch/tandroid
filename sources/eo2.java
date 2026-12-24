// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class eo2 extends mrd {
    public final boolean l;
    public final ArrayList m;
    public final vcc n;
    public h67 o;
    public co2 p;
    public do2 q;
    public long r;
    public long s;

    public eo2(da4 da4Var) {
        super((nj0) da4Var.d);
        this.o = new h67((g67) da4Var.e);
        this.l = da4Var.b;
        this.m = new ArrayList();
        this.n = new vcc();
    }

    @Override // mrd
    public final void A(wcc wccVar) {
        if (this.q != null) {
            return;
        }
        C(wccVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058 A[LOOP:1: B:33:0x0056->B:34:0x0058, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(wcc wccVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        vcc vccVar = this.n;
        wccVar.n(0, vccVar);
        long j4 = vccVar.o;
        ArrayList arrayList = this.m;
        long j5 = Long.MIN_VALUE;
        if (arrayList.isEmpty() || this.p == null || this.o.e) {
            h67 h67Var = this.o;
            j = h67Var.b;
            long j6 = h67Var.d;
            if (h67Var.f) {
                long j7 = vccVar.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.r = j4 + j;
                    this.s = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        ((bo2) arrayList.get(i)).c(this.r, this.s);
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
            co2 co2Var = new co2(wccVar, j, j5, this.o.h);
            this.p = co2Var;
            n(co2Var);
        } catch (do2 e) {
            this.q = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((bo2) arrayList.get(i2)).w = this.q;
            }
        }
    }

    @Override // mrd, nj0
    public final boolean a(s67 s67Var) {
        nj0 nj0Var = this.k;
        if (nj0Var.a(s67Var)) {
            return this.l || nj0Var.i().e.equals(s67Var.e);
        }
        return false;
    }

    @Override // nj0
    public final j77 c(fd7 fd7Var, b73 b73Var, long j) {
        bo2 bo2Var = new bo2(this.k.c(fd7Var, b73Var, j), !this.o.g, this.r, this.s, this.l);
        this.m.add(bo2Var);
        return bo2Var;
    }

    @Override // aw2, nj0
    public final void k() {
        do2 do2Var = this.q;
        if (do2Var != null) {
            throw do2Var;
        }
        super.k();
    }

    @Override // nj0
    public final void o(j77 j77Var) {
        ArrayList arrayList = this.m;
        alf.q(arrayList.remove(j77Var));
        this.k.o(((bo2) j77Var).a);
        if (!arrayList.isEmpty() || this.o.e) {
            return;
        }
        co2 co2Var = this.p;
        co2Var.getClass();
        C(co2Var.e);
    }

    @Override // aw2, nj0
    public final void q() {
        super.q();
        this.q = null;
        this.p = null;
    }

    @Override // mrd, nj0
    public final void t(s67 s67Var) {
        co2 co2Var;
        co2 co2Var2;
        boolean z = this.l;
        if (z) {
            h67 h67Var = this.o;
            this.o = s67Var.e;
            if (this.p != null) {
                ArrayList arrayList = this.m;
                if (!arrayList.isEmpty() && (co2Var2 = this.p) != null && !this.o.e) {
                    long j = co2Var2.e.m(0, this.n, 0L).k;
                    long j2 = h67Var.f ? -j : 0L;
                    h67 h67Var2 = this.o;
                    long j3 = h67Var2.f ? j : 0L;
                    long j4 = this.r;
                    long j5 = h67Var2.b;
                    long j6 = (((j2 + j3) + j5) - h67Var.b) + j4;
                    this.r = j6;
                    long j7 = h67Var2.d;
                    this.s = j7 != Long.MIN_VALUE ? (j6 + j7) - j5 : Long.MIN_VALUE;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((bo2) arrayList.get(i)).c(this.r, this.s);
                    }
                }
            }
        }
        co2 co2Var3 = this.p;
        super.t(s67Var);
        if (z && (co2Var = this.p) != null && co2Var == co2Var3) {
            C(co2Var.e);
        }
    }
}
