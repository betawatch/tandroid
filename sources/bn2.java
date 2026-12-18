// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bn2 extends xod {
    public final boolean l;
    public final ArrayList m;
    public final tac n;
    public v47 o;
    public zm2 p;
    public an2 q;
    public long r;
    public long s;

    public bn2(w84 w84Var) {
        super((ni0) w84Var.d);
        this.o = new v47((u47) w84Var.e);
        this.l = w84Var.b;
        this.m = new ArrayList();
        this.n = new tac();
    }

    @Override // xod
    public final void A(uac uacVar) {
        if (this.q != null) {
            return;
        }
        C(uacVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058 A[LOOP:1: B:33:0x0056->B:34:0x0058, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(uac uacVar) {
        long j;
        long j2;
        long j3;
        int size;
        int i;
        tac tacVar = this.n;
        uacVar.n(0, tacVar);
        long j4 = tacVar.o;
        ArrayList arrayList = this.m;
        long j5 = Long.MIN_VALUE;
        if (arrayList.isEmpty() || this.p == null || this.o.e) {
            v47 v47Var = this.o;
            j = v47Var.b;
            long j6 = v47Var.d;
            if (v47Var.f) {
                long j7 = tacVar.k;
                j += j7;
                if (j6 != Long.MIN_VALUE) {
                    j3 = j7 + j6;
                    j2 = Long.MIN_VALUE;
                    this.r = j4 + j;
                    this.s = j6 != j2 ? j2 : j4 + j3;
                    size = arrayList.size();
                    for (i = 0; i < size; i++) {
                        ((ym2) arrayList.get(i)).b(this.r, this.s);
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
            zm2 zm2Var = new zm2(uacVar, j, j5, this.o.h);
            this.p = zm2Var;
            n(zm2Var);
        } catch (an2 e) {
            this.q = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((ym2) arrayList.get(i2)).w = this.q;
            }
        }
    }

    @Override // xod, ni0
    public final boolean a(g57 g57Var) {
        ni0 ni0Var = this.k;
        if (ni0Var.a(g57Var)) {
            return this.l || ni0Var.i().e.equals(g57Var.e);
        }
        return false;
    }

    @Override // ni0
    public final x57 c(sb7 sb7Var, re3 re3Var, long j) {
        ym2 ym2Var = new ym2(this.k.c(sb7Var, re3Var, j), !this.o.g, this.r, this.s, this.l);
        this.m.add(ym2Var);
        return ym2Var;
    }

    @Override // xu2, ni0
    public final void k() {
        an2 an2Var = this.q;
        if (an2Var != null) {
            throw an2Var;
        }
        super.k();
    }

    @Override // ni0
    public final void o(x57 x57Var) {
        ArrayList arrayList = this.m;
        nif.q(arrayList.remove(x57Var));
        this.k.o(((ym2) x57Var).a);
        if (!arrayList.isEmpty() || this.o.e) {
            return;
        }
        zm2 zm2Var = this.p;
        zm2Var.getClass();
        C(zm2Var.e);
    }

    @Override // xu2, ni0
    public final void q() {
        super.q();
        this.q = null;
        this.p = null;
    }

    @Override // xod, ni0
    public final void t(g57 g57Var) {
        zm2 zm2Var;
        zm2 zm2Var2;
        boolean z = this.l;
        if (z) {
            v47 v47Var = this.o;
            this.o = g57Var.e;
            if (this.p != null) {
                ArrayList arrayList = this.m;
                if (!arrayList.isEmpty() && (zm2Var2 = this.p) != null && !this.o.e) {
                    long j = zm2Var2.e.m(0, this.n, 0L).k;
                    long j2 = v47Var.f ? -j : 0L;
                    v47 v47Var2 = this.o;
                    long j3 = v47Var2.f ? j : 0L;
                    long j4 = this.r;
                    long j5 = v47Var2.b;
                    long j6 = (((j2 + j3) + j5) - v47Var.b) + j4;
                    this.r = j6;
                    long j7 = v47Var2.d;
                    this.s = j7 != Long.MIN_VALUE ? (j6 + j7) - j5 : Long.MIN_VALUE;
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ((ym2) arrayList.get(i)).b(this.r, this.s);
                    }
                }
            }
        }
        zm2 zm2Var3 = this.p;
        super.t(g57Var);
        if (z && (zm2Var = this.p) != null && zm2Var == zm2Var3) {
            C(zm2Var.e);
        }
    }
}
