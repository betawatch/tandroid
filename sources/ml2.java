// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ml2 extends ocd {
    public final ArrayList l;
    public final n0c m;
    public final ny6 n;
    public kl2 o;
    public ll2 p;
    public long q;
    public long r;

    public ml2(oy oyVar) {
        super((ai0) oyVar.c);
        this.n = new ny6((my6) oyVar.d);
        this.l = new ArrayList();
        this.m = new n0c();
    }

    @Override // ocd
    public final void A(o0c o0cVar) {
        if (this.p != null) {
            return;
        }
        C(o0cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0056 A[LOOP:1: B:33:0x0054->B:34:0x0056, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(o0c o0cVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        n0c n0cVar = this.m;
        o0cVar.n(0, n0cVar);
        long j4 = n0cVar.o;
        ArrayList arrayList = this.l;
        boolean isEmpty = arrayList.isEmpty();
        ny6 ny6Var = this.n;
        long j5 = Long.MIN_VALUE;
        if (isEmpty || this.o == null || ny6Var.e) {
            j = ny6Var.b;
            long j6 = ny6Var.d;
            if (ny6Var.f) {
                long j7 = n0cVar.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.q = j4 + j;
                    this.r = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        jl2 jl2Var = (jl2) arrayList.get(i);
                        long j8 = this.q;
                        long j9 = this.r;
                        jl2Var.n = j8;
                        jl2Var.r = j9;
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
            kl2 kl2Var = new kl2(o0cVar, j, j5, ny6Var.h);
            this.o = kl2Var;
            n(kl2Var);
        } catch (ll2 e) {
            this.p = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((jl2) arrayList.get(i2)).s = this.p;
            }
        }
    }

    @Override // ocd, ai0
    public final boolean a(yy6 yy6Var) {
        ai0 ai0Var = this.k;
        return ai0Var.a(yy6Var) && ai0Var.i().e.equals(yy6Var.e);
    }

    @Override // ai0
    public final qz6 c(n57 n57Var, j37 j37Var, long j) {
        jl2 jl2Var = new jl2(this.k.c(n57Var, j37Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(jl2Var);
        return jl2Var;
    }

    @Override // ht2, ai0
    public final void k() {
        ll2 ll2Var = this.p;
        if (ll2Var != null) {
            throw ll2Var;
        }
        super.k();
    }

    @Override // ai0
    public final void o(qz6 qz6Var) {
        ArrayList arrayList = this.l;
        p5f.p(arrayList.remove(qz6Var));
        this.k.o(((jl2) qz6Var).a);
        if (!arrayList.isEmpty() || this.n.e) {
            return;
        }
        kl2 kl2Var = this.o;
        kl2Var.getClass();
        C(kl2Var.e);
    }

    @Override // ht2, ai0
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
