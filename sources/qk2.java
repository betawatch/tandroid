// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qk2 extends b9d {
    public final ArrayList l;
    public final bxb m;
    public final yv6 n;
    public ok2 o;
    public pk2 p;
    public long q;
    public long r;

    public qk2(px pxVar) {
        super((ch0) pxVar.c);
        this.n = new yv6((xv6) pxVar.d);
        this.l = new ArrayList();
        this.m = new bxb();
    }

    @Override // b9d
    public final void A(cxb cxbVar) {
        if (this.p != null) {
            return;
        }
        C(cxbVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0056 A[LOOP:1: B:33:0x0054->B:34:0x0056, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(cxb cxbVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        bxb bxbVar = this.m;
        cxbVar.n(0, bxbVar);
        long j4 = bxbVar.o;
        ArrayList arrayList = this.l;
        boolean isEmpty = arrayList.isEmpty();
        yv6 yv6Var = this.n;
        long j5 = Long.MIN_VALUE;
        if (isEmpty || this.o == null || yv6Var.e) {
            j = yv6Var.b;
            long j6 = yv6Var.d;
            if (yv6Var.f) {
                long j7 = bxbVar.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.q = j4 + j;
                    this.r = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        nk2 nk2Var = (nk2) arrayList.get(i);
                        long j8 = this.q;
                        long j9 = this.r;
                        nk2Var.n = j8;
                        nk2Var.r = j9;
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
            ok2 ok2Var = new ok2(cxbVar, j, j5, yv6Var.h);
            this.o = ok2Var;
            n(ok2Var);
        } catch (pk2 e) {
            this.p = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((nk2) arrayList.get(i2)).s = this.p;
            }
        }
    }

    @Override // b9d, ch0
    public final boolean a(jw6 jw6Var) {
        ch0 ch0Var = this.k;
        return ch0Var.a(jw6Var) && ch0Var.i().e.equals(jw6Var.e);
    }

    @Override // ch0
    public final cx6 c(z27 z27Var, v07 v07Var, long j) {
        nk2 nk2Var = new nk2(this.k.c(z27Var, v07Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(nk2Var);
        return nk2Var;
    }

    @Override // fs2, ch0
    public final void k() {
        pk2 pk2Var = this.p;
        if (pk2Var != null) {
            throw pk2Var;
        }
        super.k();
    }

    @Override // ch0
    public final void o(cx6 cx6Var) {
        ArrayList arrayList = this.l;
        x1f.p(arrayList.remove(cx6Var));
        this.k.o(((nk2) cx6Var).a);
        if (!arrayList.isEmpty() || this.n.e) {
            return;
        }
        ok2 ok2Var = this.o;
        ok2Var.getClass();
        C(ok2Var.e);
    }

    @Override // fs2, ch0
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
