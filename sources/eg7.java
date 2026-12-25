// default package

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class eg7 extends yv2 {
    public static final d67 s;
    public final nj0[] k;
    public final ArrayList l;
    public final lbc[] m;
    public final ArrayList n;
    public final fo2 o;
    public int p;
    public long[][] q;
    public lp2 r;

    static {
        q57 q57Var = new q57();
        q57Var.b = "MergingMediaSource";
        s = q57Var.a();
    }

    public eg7(nj0... nj0VarArr) {
        fo2 fo2Var = new fo2((byte) 18);
        this.k = nj0VarArr;
        this.o = fo2Var;
        this.n = new ArrayList(Arrays.asList(nj0VarArr));
        this.p = -1;
        this.l = new ArrayList(nj0VarArr.length);
        for (int i = 0; i < nj0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new lbc[nj0VarArr.length];
        this.q = new long[0][];
        fle.b(8, "expectedKeys");
        fle.b(2, "expectedValuesPerKey");
        cu2 c = cu2.c(8);
        lw7 lw7Var = new lw7();
        fle.b(2, "expectedValuesPerKey");
        new mw7(c).h = lw7Var;
    }

    @Override // nj0
    public final boolean a(d67 d67Var) {
        nj0[] nj0VarArr = this.k;
        return nj0VarArr.length > 0 && nj0VarArr[0].a(d67Var);
    }

    @Override // nj0
    public final u67 c(qc7 qc7Var, z63 z63Var, long j) {
        nj0[] nj0VarArr = this.k;
        int length = nj0VarArr.length;
        u67[] u67VarArr = new u67[length];
        lbc[] lbcVarArr = this.m;
        int b = lbcVarArr[0].b(qc7Var.a);
        for (int i = 0; i < length; i++) {
            qc7 a = qc7Var.a(lbcVarArr[i].l(b));
            u67VarArr[i] = nj0VarArr[i].c(a, z63Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new dg7(a, u67VarArr[i]));
        }
        return new cg7(this.o, this.q[b], u67VarArr);
    }

    @Override // nj0
    public final d67 i() {
        nj0[] nj0VarArr = this.k;
        return nj0VarArr.length > 0 ? nj0VarArr[0].i() : s;
    }

    @Override // yv2, nj0
    public final void k() {
        lp2 lp2Var = this.r;
        if (lp2Var != null) {
            throw lp2Var;
        }
        super.k();
    }

    @Override // nj0
    public final void m(kmc kmcVar) {
        this.j = swc.r(null);
        int i = 0;
        while (true) {
            nj0[] nj0VarArr = this.k;
            if (i >= nj0VarArr.length) {
                return;
            }
            y(Integer.valueOf(i), nj0VarArr[i]);
            i++;
        }
    }

    @Override // nj0
    public final void o(u67 u67Var) {
        cg7 cg7Var = (cg7) u67Var;
        int i = 0;
        while (true) {
            nj0[] nj0VarArr = this.k;
            if (i >= nj0VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            boolean[] zArr = cg7Var.b;
            u67[] u67VarArr = cg7Var.a;
            u67 u67Var2 = zArr[i] ? ((bbc) u67VarArr[i]).a : u67VarArr[i];
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((dg7) list.get(i2)).b.equals(u67Var2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            nj0VarArr[i].o(cg7Var.b[i] ? ((bbc) u67VarArr[i]).a : u67VarArr[i]);
            i++;
        }
    }

    @Override // yv2, nj0
    public final void q() {
        super.q();
        Arrays.fill(this.m, (Object) null);
        this.p = -1;
        this.r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // nj0
    public final void t(d67 d67Var) {
        this.k[0].t(d67Var);
    }

    @Override // yv2
    public final qc7 u(Integer num, qc7 qc7Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((dg7) list.get(i)).a.equals(qc7Var)) {
                return ((dg7) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override // yv2
    public final void x(Integer num, nj0 nj0Var, lbc lbcVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = lbcVar.h();
                this.p = i;
            } else {
                int h = lbcVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new lp2();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            lbc[] lbcVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i, lbcVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(nj0Var);
            lbcVarArr[num.intValue()] = lbcVar;
            if (arrayList.isEmpty()) {
                n(lbcVarArr[0]);
            }
        }
    }
}
