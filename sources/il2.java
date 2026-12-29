// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class il2 extends w4g {
    public final boolean l;
    public final ArrayList m;
    public final cqe n;
    public j07 o;
    public gl2 p;
    public hl2 q;
    public long r;
    public long s;

    public il2(i64 i64Var) {
        super((ri0) i64Var.d);
        this.o = new j07((i07) i64Var.e);
        this.l = i64Var.b;
        this.m = new ArrayList();
        this.n = new cqe();
    }

    @Override // w4g
    public final void A(dqe dqeVar) {
        if (this.q != null) {
            return;
        }
        C(dqeVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058 A[LOOP:1: B:33:0x0056->B:34:0x0058, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(dqe dqeVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        cqe cqeVar = this.n;
        dqeVar.n(0, cqeVar);
        long j4 = cqeVar.o;
        ArrayList arrayList = this.m;
        long j5 = Long.MIN_VALUE;
        if (arrayList.isEmpty() || this.p == null || this.o.e) {
            j07 j07Var = this.o;
            j = j07Var.b;
            long j6 = j07Var.d;
            if (j07Var.f) {
                long j7 = cqeVar.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.r = j4 + j;
                    this.s = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        ((fl2) arrayList.get(i)).c(this.r, this.s);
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
            gl2 gl2Var = new gl2(dqeVar, j, j5, this.o.h);
            this.p = gl2Var;
            n(gl2Var);
        } catch (hl2 e) {
            this.q = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((fl2) arrayList.get(i2)).w = this.q;
            }
        }
    }

    @Override // w4g, ri0
    public final boolean a(u07 u07Var) {
        ri0 ri0Var = this.k;
        if (ri0Var.a(u07Var)) {
            return this.l || ri0Var.i().e.equals(u07Var.e);
        }
        return false;
    }

    @Override // ri0
    public final m17 c(h77 h77Var, cl2 cl2Var, long j) {
        fl2 fl2Var = new fl2(this.k.c(h77Var, cl2Var, j), !this.o.g, this.r, this.s, this.l);
        this.m.add(fl2Var);
        return fl2Var;
    }

    @Override // et2, ri0
    public final void k() {
        hl2 hl2Var = this.q;
        if (hl2Var != null) {
            throw hl2Var;
        }
        super.k();
    }

    @Override // ri0
    public final void o(m17 m17Var) {
        ArrayList arrayList = this.m;
        wyh.q(arrayList.remove(m17Var));
        this.k.o(((fl2) m17Var).a);
        if (!arrayList.isEmpty() || this.o.e) {
            return;
        }
        gl2 gl2Var = this.p;
        gl2Var.getClass();
        C(gl2Var.e);
    }

    @Override // et2, ri0
    public final void q() {
        super.q();
        this.q = null;
        this.p = null;
    }

    @Override // w4g, ri0
    public final void t(u07 u07Var) {
        gl2 gl2Var;
        gl2 gl2Var2;
        boolean z = this.l;
        if (z) {
            j07 j07Var = this.o;
            this.o = u07Var.e;
            if (this.p != null) {
                ArrayList arrayList = this.m;
                if (!arrayList.isEmpty() && (gl2Var2 = this.p) != null && !this.o.e) {
                    long j = gl2Var2.e.m(0, this.n, 0L).k;
                    long j2 = j07Var.f ? -j : 0L;
                    j07 j07Var2 = this.o;
                    long j3 = j07Var2.f ? j : 0L;
                    long j4 = this.r;
                    long j5 = j07Var2.b;
                    long j6 = (((j2 + j3) + j5) - j07Var.b) + j4;
                    this.r = j6;
                    long j7 = j07Var2.d;
                    this.s = j7 != Long.MIN_VALUE ? (j6 + j7) - j5 : Long.MIN_VALUE;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((fl2) arrayList.get(i)).c(this.r, this.s);
                    }
                }
            }
        }
        gl2 gl2Var3 = this.p;
        super.t(u07Var);
        if (z && (gl2Var = this.p) != null && gl2Var == gl2Var3) {
            C(gl2Var.e);
        }
    }
}
