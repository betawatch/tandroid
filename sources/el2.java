// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class el2 extends aad {
    public final ArrayList l;
    public final vxb m;
    public final sw6 n;
    public cl2 o;
    public dl2 p;
    public long q;
    public long r;

    public el2(ey eyVar) {
        super((qh0) eyVar.c);
        this.n = new sw6((rw6) eyVar.d);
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
        sw6 sw6Var = this.n;
        long j5 = Long.MIN_VALUE;
        if (isEmpty || this.o == null || sw6Var.e) {
            j = sw6Var.b;
            long j6 = sw6Var.d;
            if (sw6Var.f) {
                long j7 = vxbVar.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.q = j4 + j;
                    this.r = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        bl2 bl2Var = (bl2) arrayList.get(i);
                        long j8 = this.q;
                        long j9 = this.r;
                        bl2Var.n = j8;
                        bl2Var.r = j9;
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
            cl2 cl2Var = new cl2(wxbVar, j, j5, sw6Var.h);
            this.o = cl2Var;
            n(cl2Var);
        } catch (dl2 e) {
            this.p = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((bl2) arrayList.get(i2)).s = this.p;
            }
        }
    }

    @Override // aad, qh0
    public final boolean a(dx6 dx6Var) {
        qh0 qh0Var = this.k;
        return qh0Var.a(dx6Var) && qh0Var.i().e.equals(dx6Var.e);
    }

    @Override // qh0
    public final vx6 c(t37 t37Var, p17 p17Var, long j) {
        bl2 bl2Var = new bl2(this.k.c(t37Var, p17Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(bl2Var);
        return bl2Var;
    }

    @Override // ys2, qh0
    public final void k() {
        dl2 dl2Var = this.p;
        if (dl2Var != null) {
            throw dl2Var;
        }
        super.k();
    }

    @Override // qh0
    public final void o(vx6 vx6Var) {
        ArrayList arrayList = this.l;
        v2f.p(arrayList.remove(vx6Var));
        this.k.o(((bl2) vx6Var).a);
        if (!arrayList.isEmpty() || this.n.e) {
            return;
        }
        cl2 cl2Var = this.o;
        cl2Var.getClass();
        C(cl2Var.e);
    }

    @Override // ys2, qh0
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
