// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dl2 extends pbd {
    public final ArrayList l;
    public final mzb m;
    public final cx6 n;
    public bl2 o;
    public cl2 p;
    public long q;
    public long r;

    public dl2(ey eyVar) {
        super((qh0) eyVar.c);
        this.n = new cx6((bx6) eyVar.d);
        this.l = new ArrayList();
        this.m = new mzb();
    }

    @Override // pbd
    public final void A(nzb nzbVar) {
        if (this.p != null) {
            return;
        }
        C(nzbVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0056 A[LOOP:1: B:33:0x0054->B:34:0x0056, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(nzb nzbVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        mzb mzbVar = this.m;
        nzbVar.n(0, mzbVar);
        long j4 = mzbVar.o;
        ArrayList arrayList = this.l;
        boolean isEmpty = arrayList.isEmpty();
        cx6 cx6Var = this.n;
        long j5 = Long.MIN_VALUE;
        if (isEmpty || this.o == null || cx6Var.e) {
            j = cx6Var.b;
            long j6 = cx6Var.d;
            if (cx6Var.f) {
                long j7 = mzbVar.k;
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
            bl2 bl2Var = new bl2(nzbVar, j, j5, cx6Var.h);
            this.o = bl2Var;
            n(bl2Var);
        } catch (cl2 e) {
            this.p = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((al2) arrayList.get(i2)).s = this.p;
            }
        }
    }

    @Override // pbd, qh0
    public final boolean a(nx6 nx6Var) {
        qh0 qh0Var = this.k;
        return qh0Var.a(nx6Var) && qh0Var.i().e.equals(nx6Var.e);
    }

    @Override // qh0
    public final gy6 c(d47 d47Var, z17 z17Var, long j) {
        al2 al2Var = new al2(this.k.c(d47Var, z17Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(al2Var);
        return al2Var;
    }

    @Override // ys2, qh0
    public final void k() {
        cl2 cl2Var = this.p;
        if (cl2Var != null) {
            throw cl2Var;
        }
        super.k();
    }

    @Override // qh0
    public final void o(gy6 gy6Var) {
        ArrayList arrayList = this.l;
        q4f.p(arrayList.remove(gy6Var));
        this.k.o(((al2) gy6Var).a);
        if (!arrayList.isEmpty() || this.n.e) {
            return;
        }
        bl2 bl2Var = this.o;
        bl2Var.getClass();
        C(bl2Var.e);
    }

    @Override // ys2, qh0
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
