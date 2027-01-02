// default package

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class i47 extends sq2 {
    public static final pu6 s;
    public final ki0[] k;
    public final ArrayList l;
    public final dze[] m;
    public final ArrayList n;
    public final qh7 o;
    public int p;
    public long[][] q;
    public ik2 r;

    static {
        cu6 cu6Var = new cu6();
        cu6Var.b = "MergingMediaSource";
        s = cu6Var.a();
    }

    public i47(ki0... ki0VarArr) {
        qh7 qh7Var = new qh7((byte) 18);
        this.k = ki0VarArr;
        this.o = qh7Var;
        this.n = new ArrayList(Arrays.asList(ki0VarArr));
        this.p = -1;
        this.l = new ArrayList(ki0VarArr.length);
        for (int i = 0; i < ki0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new dze[ki0VarArr.length];
        this.q = new long[0][];
        inh.b(8, "expectedKeys");
        inh.b(2, "expectedValuesPerKey");
        wo2 c = wo2.c(8);
        bk7 bk7Var = new bk7();
        inh.b(2, "expectedValuesPerKey");
        new ck7(c).h = bk7Var;
    }

    @Override // ki0
    public final boolean a(pu6 pu6Var) {
        ki0[] ki0VarArr = this.k;
        return ki0VarArr.length > 0 && ki0VarArr[0].a(pu6Var);
    }

    @Override // ki0
    public final hv6 c(c17 c17Var, qg2 qg2Var, long j) {
        ki0[] ki0VarArr = this.k;
        int length = ki0VarArr.length;
        hv6[] hv6VarArr = new hv6[length];
        dze[] dzeVarArr = this.m;
        int b = dzeVarArr[0].b(c17Var.a);
        for (int i = 0; i < length; i++) {
            c17 a = c17Var.a(dzeVarArr[i].l(b));
            hv6VarArr[i] = ki0VarArr[i].c(a, qg2Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new h47(a, hv6VarArr[i]));
        }
        return new g47(this.o, this.q[b], hv6VarArr);
    }

    @Override // ki0
    public final pu6 i() {
        ki0[] ki0VarArr = this.k;
        return ki0VarArr.length > 0 ? ki0VarArr[0].i() : s;
    }

    @Override // sq2, ki0
    public final void k() {
        ik2 ik2Var = this.r;
        if (ik2Var != null) {
            throw ik2Var;
        }
        super.k();
    }

    @Override // ki0
    public final void m(m9f m9fVar) {
        this.j = ojf.r(null);
        int i = 0;
        while (true) {
            ki0[] ki0VarArr = this.k;
            if (i >= ki0VarArr.length) {
                return;
            }
            y(Integer.valueOf(i), ki0VarArr[i]);
            i++;
        }
    }

    @Override // ki0
    public final void o(hv6 hv6Var) {
        g47 g47Var = (g47) hv6Var;
        int i = 0;
        while (true) {
            ki0[] ki0VarArr = this.k;
            if (i >= ki0VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            boolean[] zArr = g47Var.b;
            hv6[] hv6VarArr = g47Var.a;
            hv6 hv6Var2 = zArr[i] ? ((tye) hv6VarArr[i]).a : hv6VarArr[i];
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((h47) list.get(i2)).b.equals(hv6Var2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            ki0VarArr[i].o(g47Var.b[i] ? ((tye) hv6VarArr[i]).a : hv6VarArr[i]);
            i++;
        }
    }

    @Override // sq2, ki0
    public final void q() {
        super.q();
        Arrays.fill(this.m, (Object) null);
        this.p = -1;
        this.r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // ki0
    public final void t(pu6 pu6Var) {
        this.k[0].t(pu6Var);
    }

    @Override // sq2
    public final c17 u(Integer num, c17 c17Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((h47) list.get(i)).a.equals(c17Var)) {
                return ((h47) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override // sq2
    public final void x(Integer num, ki0 ki0Var, dze dzeVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = dzeVar.h();
                this.p = i;
            } else {
                int h = dzeVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new ik2();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            dze[] dzeVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i, dzeVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(ki0Var);
            dzeVarArr[num.intValue()] = dzeVar;
            if (arrayList.isEmpty()) {
                n(dzeVarArr[0]);
            }
        }
    }
}
