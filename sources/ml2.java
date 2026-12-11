// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ml2 extends gcd {
    public final ArrayList l;
    public final i0c m;
    public final by6 n;
    public kl2 o;
    public ll2 p;
    public long q;
    public long r;

    public ml2(ny nyVar) {
        super((bi0) nyVar.c);
        this.n = new by6((ay6) nyVar.d);
        this.l = new ArrayList();
        this.m = new i0c();
    }

    @Override // gcd
    public final void A(j0c j0cVar) {
        if (this.p != null) {
            return;
        }
        C(j0cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0056 A[LOOP:1: B:33:0x0054->B:34:0x0056, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(j0c j0cVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        i0c i0cVar = this.m;
        j0cVar.n(0, i0cVar);
        long j4 = i0cVar.o;
        ArrayList arrayList = this.l;
        boolean isEmpty = arrayList.isEmpty();
        by6 by6Var = this.n;
        long j5 = Long.MIN_VALUE;
        if (isEmpty || this.o == null || by6Var.e) {
            j = by6Var.b;
            long j6 = by6Var.d;
            if (by6Var.f) {
                long j7 = i0cVar.k;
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
            kl2 kl2Var = new kl2(j0cVar, j, j5, by6Var.h);
            this.o = kl2Var;
            n(kl2Var);
        } catch (ll2 e) {
            this.p = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((jl2) arrayList.get(i2)).s = this.p;
            }
        }
    }

    @Override // gcd, bi0
    public final boolean a(my6 my6Var) {
        bi0 bi0Var = this.k;
        return bi0Var.a(my6Var) && bi0Var.i().e.equals(my6Var.e);
    }

    @Override // bi0
    public final ez6 c(b57 b57Var, x27 x27Var, long j) {
        jl2 jl2Var = new jl2(this.k.c(b57Var, x27Var, j), !this.n.g, this.q, this.r, 0);
        this.l.add(jl2Var);
        return jl2Var;
    }

    @Override // gt2, bi0
    public final void k() {
        ll2 ll2Var = this.p;
        if (ll2Var != null) {
            throw ll2Var;
        }
        super.k();
    }

    @Override // bi0
    public final void o(ez6 ez6Var) {
        ArrayList arrayList = this.l;
        g5f.p(arrayList.remove(ez6Var));
        this.k.o(((jl2) ez6Var).a);
        if (!arrayList.isEmpty() || this.n.e) {
            return;
        }
        kl2 kl2Var = this.o;
        kl2Var.getClass();
        C(kl2Var.e);
    }

    @Override // gt2, bi0
    public final void q() {
        super.q();
        this.p = null;
        this.o = null;
    }
}
