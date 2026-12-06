// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class il2 extends vbd {
    public final ArrayList l;
    public final tzb m;
    public final ix6 n;
    public gl2 o;
    public hl2 p;
    public long q;
    public long r;

    public il2(jy jyVar) {
        super((uh0) jyVar.c);
        this.n = new ix6((hx6) jyVar.d);
        this.l = new ArrayList();
        this.m = new tzb();
    }

    @Override // vbd
    public final void A(uzb uzbVar) {
        if (this.p != null) {
            return;
        }
        C(uzbVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0056 A[LOOP:1: B:33:0x0054->B:34:0x0056, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(uzb uzbVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        tzb tzbVar = this.m;
        uzbVar.n(0, tzbVar);
        long j4 = tzbVar.o;
        ArrayList arrayList = this.l;
        boolean isEmpty = arrayList.isEmpty();
        ix6 ix6Var = this.n;
        long j5 = Long.MIN_VALUE;
        if (isEmpty || this.o == null || ix6Var.e) {
            j = ix6Var.b;
            long j6 = ix6Var.d;
            if (ix6Var.f) {
                long j7 = tzbVar.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.q = j4 + j;
                    this.r = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        fl2 fl2Var = (fl2) arrayList.get(i);
                        long j8 = this.q;
                        long j9 = this.r;
                        fl2Var.n = j8;
                        fl2Var.r = j9;
                    }
                    j5 = j3;
                }
            }
            j2 = Long.MIN_VALUE;
            j3 = j6;
            this.q = j4 + j;
            this.r = j6 != j2 ? j2 : j4 + j3;
            size = arrayList.size();
            while (i < size) {
            }
            j5 = j3;
        } else {
            j = this.q - j4;
            long j10 = this.r;
            if (j10 != Long.MIN_VALUE) {
                j5 = j10 - j4;
            }
        }
        try {
            gl2 gl2Var = new gl2(uzbVar, j, j5, ix6Var.h);
            this.o = gl2Var;
            n(gl2Var);
        } catch (hl2 e) {
            this.p = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((fl2) arrayList.get(i2)).s = this.p;
            }
        }
    }

    @Override // vbd, uh0
    public final boolean a(tx6 tx6Var) {
        uh0 uh0Var = this.k;
        return uh0Var.a(tx6Var) && uh0Var.i().e.equals(tx6Var.e);
    }

    @Override // uh0
    public final ly6 c(j47 j47Var, f27 f27Var, long j) {
        fl2 fl2Var = new fl2(this.k.c(j47Var, f27Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(fl2Var);
        return fl2Var;
    }

    @Override // ct2, uh0
    public final void k() {
        hl2 hl2Var = this.p;
        if (hl2Var != null) {
            throw hl2Var;
        }
        super.k();
    }

    @Override // uh0
    public final void o(ly6 ly6Var) {
        ArrayList arrayList = this.l;
        u4f.p(arrayList.remove(ly6Var));
        this.k.o(((fl2) ly6Var).a);
        if (!arrayList.isEmpty() || this.n.e) {
            return;
        }
        gl2 gl2Var = this.o;
        gl2Var.getClass();
        C(gl2Var.e);
    }

    @Override // ct2, uh0
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
