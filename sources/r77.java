// default package

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class r77 extends ys2 {
    public static final nx6 s;
    public final qh0[] k;
    public final ArrayList l;
    public final nzb[] m;
    public final ArrayList n;
    public final il7 o;
    public int p;
    public long[][] q;
    public nm2 r;

    static {
        ax6 ax6Var = new ax6();
        ax6Var.a = "MergingMediaSource";
        s = ax6Var.a();
    }

    public r77(qh0... qh0VarArr) {
        il7 il7Var = new il7((byte) 17);
        this.k = qh0VarArr;
        this.o = il7Var;
        this.n = new ArrayList(Arrays.asList(qh0VarArr));
        this.p = -1;
        this.l = new ArrayList(qh0VarArr.length);
        for (int i = 0; i < qh0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new nzb[qh0VarArr.length];
        this.q = new long[0][];
        u4e.b(8, "expectedKeys");
        u4e.b(2, "expectedValuesPerKey");
        cr2 c = cr2.c(8);
        rn7 rn7Var = new rn7();
        u4e.b(2, "expectedValuesPerKey");
        new sn7(c).h = rn7Var;
    }

    @Override // qh0
    public final boolean a(nx6 nx6Var) {
        qh0[] qh0VarArr = this.k;
        return qh0VarArr.length > 0 && qh0VarArr[0].a(nx6Var);
    }

    @Override // qh0
    public final gy6 c(d47 d47Var, z17 z17Var, long j) {
        qh0[] qh0VarArr = this.k;
        int length = qh0VarArr.length;
        gy6[] gy6VarArr = new gy6[length];
        nzb[] nzbVarArr = this.m;
        int b = nzbVarArr[0].b(d47Var.a);
        for (int i = 0; i < length; i++) {
            d47 a = d47Var.a(nzbVarArr[i].l(b));
            gy6VarArr[i] = qh0VarArr[i].c(a, z17Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new q77(a, gy6VarArr[i]));
        }
        return new p77(this.o, this.q[b], gy6VarArr);
    }

    @Override // qh0
    public final nx6 i() {
        qh0[] qh0VarArr = this.k;
        return qh0VarArr.length > 0 ? qh0VarArr[0].i() : s;
    }

    @Override // ys2, qh0
    public final void k() {
        nm2 nm2Var = this.r;
        if (nm2Var != null) {
            throw nm2Var;
        }
        super.k();
    }

    @Override // qh0
    public final void m(hac hacVar) {
        this.j = wjc.q(null);
        int i = 0;
        while (true) {
            qh0[] qh0VarArr = this.k;
            if (i >= qh0VarArr.length) {
                return;
            }
            y(Integer.valueOf(i), qh0VarArr[i]);
            i++;
        }
    }

    @Override // qh0
    public final void o(gy6 gy6Var) {
        p77 p77Var = (p77) gy6Var;
        int i = 0;
        while (true) {
            qh0[] qh0VarArr = this.k;
            if (i >= qh0VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            boolean[] zArr = p77Var.b;
            gy6[] gy6VarArr = p77Var.a;
            gy6 gy6Var2 = zArr[i] ? ((ezb) gy6VarArr[i]).a : gy6VarArr[i];
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((q77) list.get(i2)).b.equals(gy6Var2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            qh0VarArr[i].o(p77Var.b[i] ? ((ezb) gy6VarArr[i]).a : gy6VarArr[i]);
            i++;
        }
    }

    @Override // ys2, qh0
    public final void q() {
        super.q();
        Arrays.fill(this.m, (Object) null);
        this.p = -1;
        this.r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // qh0
    public final void t(nx6 nx6Var) {
        this.k[0].t(nx6Var);
    }

    @Override // ys2
    public final d47 u(Integer num, d47 d47Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((q77) list.get(i)).a.equals(d47Var)) {
                return ((q77) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override // ys2
    public final void x(Integer num, qh0 qh0Var, nzb nzbVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = nzbVar.h();
                this.p = i;
            } else {
                int h = nzbVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new nm2();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            nzb[] nzbVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i, nzbVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(qh0Var);
            nzbVarArr[num.intValue()] = nzbVar;
            if (arrayList.isEmpty()) {
                n(nzbVarArr[0]);
            }
        }
    }
}
