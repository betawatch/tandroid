// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class hl2 extends b1g {
    public final boolean l;
    public final ArrayList m;
    public final bne n;
    public cz6 o;
    public fl2 p;
    public gl2 q;
    public long r;
    public long s;

    public hl2(h64 h64Var) {
        super((ri0) h64Var.d);
        this.o = new cz6((bz6) h64Var.e);
        this.l = h64Var.b;
        this.m = new ArrayList();
        this.n = new bne();
    }

    @Override // b1g
    public final void A(cne cneVar) {
        if (this.q != null) {
            return;
        }
        C(cneVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058 A[LOOP:1: B:33:0x0056->B:34:0x0058, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(cne cneVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        bne bneVar = this.n;
        cneVar.n(0, bneVar);
        long j4 = bneVar.o;
        ArrayList arrayList = this.m;
        long j5 = Long.MIN_VALUE;
        if (arrayList.isEmpty() || this.p == null || this.o.e) {
            cz6 cz6Var = this.o;
            j = cz6Var.b;
            long j6 = cz6Var.d;
            if (cz6Var.f) {
                long j7 = bneVar.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.r = j4 + j;
                    this.s = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        ((el2) arrayList.get(i)).c(this.r, this.s);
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
            fl2 fl2Var = new fl2(cneVar, j, j5, this.o.h);
            this.p = fl2Var;
            n(fl2Var);
        } catch (gl2 e) {
            this.q = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((el2) arrayList.get(i2)).w = this.q;
            }
        }
    }

    @Override // b1g, ri0
    public final boolean a(nz6 nz6Var) {
        ri0 ri0Var = this.k;
        if (ri0Var.a(nz6Var)) {
            return this.l || ri0Var.i().e.equals(nz6Var.e);
        }
        return false;
    }

    @Override // ri0
    public final f07 c(a67 a67Var, bl2 bl2Var, long j) {
        el2 el2Var = new el2(this.k.c(a67Var, bl2Var, j), !this.o.g, this.r, this.s, this.l);
        this.m.add(el2Var);
        return el2Var;
    }

    @Override // dt2, ri0
    public final void k() {
        gl2 gl2Var = this.q;
        if (gl2Var != null) {
            throw gl2Var;
        }
        super.k();
    }

    @Override // ri0
    public final void o(f07 f07Var) {
        ArrayList arrayList = this.m;
        evh.q(arrayList.remove(f07Var));
        this.k.o(((el2) f07Var).a);
        if (!arrayList.isEmpty() || this.o.e) {
            return;
        }
        fl2 fl2Var = this.p;
        fl2Var.getClass();
        C(fl2Var.e);
    }

    @Override // dt2, ri0
    public final void q() {
        super.q();
        this.q = null;
        this.p = null;
    }

    @Override // b1g, ri0
    public final void t(nz6 nz6Var) {
        fl2 fl2Var;
        fl2 fl2Var2;
        boolean z = this.l;
        if (z) {
            cz6 cz6Var = this.o;
            this.o = nz6Var.e;
            if (this.p != null) {
                ArrayList arrayList = this.m;
                if (!arrayList.isEmpty() && (fl2Var2 = this.p) != null && !this.o.e) {
                    long j = fl2Var2.e.m(0, this.n, 0L).k;
                    long j2 = cz6Var.f ? -j : 0L;
                    cz6 cz6Var2 = this.o;
                    long j3 = cz6Var2.f ? j : 0L;
                    long j4 = this.r;
                    long j5 = cz6Var2.b;
                    long j6 = (((j2 + j3) + j5) - cz6Var.b) + j4;
                    this.r = j6;
                    long j7 = cz6Var2.d;
                    this.s = j7 != Long.MIN_VALUE ? (j6 + j7) - j5 : Long.MIN_VALUE;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((el2) arrayList.get(i)).c(this.r, this.s);
                    }
                }
            }
        }
        fl2 fl2Var3 = this.p;
        super.t(nz6Var);
        if (z && (fl2Var = this.p) != null && fl2Var == fl2Var3) {
            C(fl2Var.e);
        }
    }
}
