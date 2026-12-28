// default package

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class m97 extends dt2 {
    public static final nz6 s;
    public final ri0[] k;
    public final ArrayList l;
    public final cne[] m;
    public final ArrayList n;
    public final gn7 o;
    public int p;
    public long[][] q;
    public qm2 r;

    static {
        az6 az6Var = new az6();
        az6Var.b = "MergingMediaSource";
        s = az6Var.a();
    }

    public m97(ri0... ri0VarArr) {
        gn7 gn7Var = new gn7();
        this.k = ri0VarArr;
        this.o = gn7Var;
        this.n = new ArrayList(Arrays.asList(ri0VarArr));
        this.p = -1;
        this.l = new ArrayList(ri0VarArr.length);
        for (int i = 0; i < ri0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new cne[ri0VarArr.length];
        this.q = new long[0][];
        ebh.b(8, "expectedKeys");
        ebh.b(2, "expectedValuesPerKey");
        hr2 c = hr2.c(8);
        rp7 rp7Var = new rp7();
        ebh.b(2, "expectedValuesPerKey");
        new sp7(c).h = rp7Var;
    }

    @Override // ri0
    public final boolean a(nz6 nz6Var) {
        ri0[] ri0VarArr = this.k;
        return ri0VarArr.length > 0 && ri0VarArr[0].a(nz6Var);
    }

    @Override // ri0
    public final f07 c(a67 a67Var, bl2 bl2Var, long j) {
        ri0[] ri0VarArr = this.k;
        int length = ri0VarArr.length;
        f07[] f07VarArr = new f07[length];
        cne[] cneVarArr = this.m;
        int b = cneVarArr[0].b(a67Var.a);
        for (int i = 0; i < length; i++) {
            a67 a = a67Var.a(cneVarArr[i].l(b));
            f07VarArr[i] = ri0VarArr[i].c(a, bl2Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new l97(a, f07VarArr[i]));
        }
        return new k97(this.o, this.q[b], f07VarArr);
    }

    @Override // ri0
    public final nz6 i() {
        ri0[] ri0VarArr = this.k;
        return ri0VarArr.length > 0 ? ri0VarArr[0].i() : s;
    }

    @Override // dt2, ri0
    public final void k() {
        qm2 qm2Var = this.r;
        if (qm2Var != null) {
            throw qm2Var;
        }
        super.k();
    }

    @Override // ri0
    public final void m(yxe yxeVar) {
        this.j = t7f.r(null);
        int i = 0;
        while (true) {
            ri0[] ri0VarArr = this.k;
            if (i >= ri0VarArr.length) {
                return;
            }
            y(Integer.valueOf(i), ri0VarArr[i]);
            i++;
        }
    }

    @Override // ri0
    public final void o(f07 f07Var) {
        k97 k97Var = (k97) f07Var;
        int i = 0;
        while (true) {
            ri0[] ri0VarArr = this.k;
            if (i >= ri0VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            boolean[] zArr = k97Var.b;
            f07[] f07VarArr = k97Var.a;
            f07 f07Var2 = zArr[i] ? ((sme) f07VarArr[i]).a : f07VarArr[i];
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((l97) list.get(i2)).b.equals(f07Var2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            ri0VarArr[i].o(k97Var.b[i] ? ((sme) f07VarArr[i]).a : f07VarArr[i]);
            i++;
        }
    }

    @Override // dt2, ri0
    public final void q() {
        super.q();
        Arrays.fill(this.m, (Object) null);
        this.p = -1;
        this.r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // ri0
    public final void t(nz6 nz6Var) {
        this.k[0].t(nz6Var);
    }

    @Override // dt2
    public final a67 u(Integer num, a67 a67Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((l97) list.get(i)).a.equals(a67Var)) {
                return ((l97) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override // dt2
    public final void x(Integer num, ri0 ri0Var, cne cneVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = cneVar.h();
                this.p = i;
            } else {
                int h = cneVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new qm2();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            cne[] cneVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i, cneVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(ri0Var);
            cneVarArr[num.intValue()] = cneVar;
            if (arrayList.isEmpty()) {
                n(cneVarArr[0]);
            }
        }
    }
}
