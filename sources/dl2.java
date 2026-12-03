// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dl2 extends aad {
    public final ArrayList l;
    public final vxb m;
    public final qw6 n;
    public bl2 o;
    public cl2 p;
    public long q;
    public long r;

    public dl2(dy dyVar) {
        super((ph0) dyVar.c);
        this.n = new qw6((pw6) dyVar.d);
        this.l = new ArrayList();
        this.m = new vxb();
    }

    @Override // aad
    public final void A(wxb wxbVar) {
        if (this.p != null) {
            return;
        }
        C(wxbVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0056 A[LOOP:1: B:33:0x0054->B:34:0x0056, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(wxb wxbVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        vxb vxbVar = this.m;
        wxbVar.n(0, vxbVar);
        long j4 = vxbVar.o;
        ArrayList arrayList = this.l;
        boolean isEmpty = arrayList.isEmpty();
        qw6 qw6Var = this.n;
        long j5 = Long.MIN_VALUE;
        if (isEmpty || this.o == null || qw6Var.e) {
            j = qw6Var.b;
            long j6 = qw6Var.d;
            if (qw6Var.f) {
                long j7 = vxbVar.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.q = j4 + j;
                    this.r = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        al2 al2Var = (al2) arrayList.get(i);
                        long j8 = this.q;
                        long j9 = this.r;
                        al2Var.n = j8;
                        al2Var.r = j9;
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
            bl2 bl2Var = new bl2(wxbVar, j, j5, qw6Var.h);
            this.o = bl2Var;
            n(bl2Var);
        } catch (cl2 e) {
            this.p = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((al2) arrayList.get(i2)).s = this.p;
            }
        }
    }

    @Override // aad, ph0
    public final boolean a(bx6 bx6Var) {
        ph0 ph0Var = this.k;
        return ph0Var.a(bx6Var) && ph0Var.i().e.equals(bx6Var.e);
    }

    @Override // ph0
    public final tx6 c(r37 r37Var, n17 n17Var, long j) {
        al2 al2Var = new al2(this.k.c(r37Var, n17Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(al2Var);
        return al2Var;
    }

    @Override // xs2, ph0
    public final void k() {
        cl2 cl2Var = this.p;
        if (cl2Var != null) {
            throw cl2Var;
        }
        super.k();
    }

    @Override // ph0
    public final void o(tx6 tx6Var) {
        ArrayList arrayList = this.l;
        v2f.p(arrayList.remove(tx6Var));
        this.k.o(((al2) tx6Var).a);
        if (!arrayList.isEmpty() || this.n.e) {
            return;
        }
        bl2 bl2Var = this.o;
        bl2Var.getClass();
        C(bl2Var.e);
    }

    @Override // xs2, ph0
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
