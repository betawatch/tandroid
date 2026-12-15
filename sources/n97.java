// default package

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class n97 extends st2 {
    public static final kz6 s;
    public final bi0[] k;
    public final ArrayList l;
    public final h2c[] m;
    public final ArrayList n;
    public final hn7 o;
    public int p;
    public long[][] q;
    public in2 r;

    static {
        xy6 xy6Var = new xy6();
        xy6Var.a = "MergingMediaSource";
        s = xy6Var.a();
    }

    public n97(bi0... bi0VarArr) {
        hn7 hn7Var = new hn7((byte) 17);
        this.k = bi0VarArr;
        this.o = hn7Var;
        this.n = new ArrayList(Arrays.asList(bi0VarArr));
        this.p = -1;
        this.l = new ArrayList(bi0VarArr.length);
        for (int i = 0; i < bi0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new h2c[bi0VarArr.length];
        this.q = new long[0][];
        s7e.b(8, "expectedKeys");
        s7e.b(2, "expectedValuesPerKey");
        wr2 c = wr2.c(8);
        qp7 qp7Var = new qp7();
        s7e.b(2, "expectedValuesPerKey");
        new rp7(c).h = qp7Var;
    }

    @Override // bi0
    public final boolean a(kz6 kz6Var) {
        bi0[] bi0VarArr = this.k;
        return bi0VarArr.length > 0 && bi0VarArr[0].a(kz6Var);
    }

    @Override // bi0
    public final c07 c(z57 z57Var, v37 v37Var, long j) {
        bi0[] bi0VarArr = this.k;
        int length = bi0VarArr.length;
        c07[] c07VarArr = new c07[length];
        h2c[] h2cVarArr = this.m;
        int b = h2cVarArr[0].b(z57Var.a);
        for (int i = 0; i < length; i++) {
            z57 a = z57Var.a(h2cVarArr[i].l(b));
            c07VarArr[i] = bi0VarArr[i].c(a, v37Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new m97(a, c07VarArr[i]));
        }
        return new l97(this.o, this.q[b], c07VarArr);
    }

    @Override // bi0
    public final kz6 i() {
        bi0[] bi0VarArr = this.k;
        return bi0VarArr.length > 0 ? bi0VarArr[0].i() : s;
    }

    @Override // st2, bi0
    public final void k() {
        in2 in2Var = this.r;
        if (in2Var != null) {
            throw in2Var;
        }
        super.k();
    }

    @Override // bi0
    public final void m(bdc bdcVar) {
        this.j = nmc.q(null);
        int i = 0;
        while (true) {
            bi0[] bi0VarArr = this.k;
            if (i >= bi0VarArr.length) {
                return;
            }
            y(Integer.valueOf(i), bi0VarArr[i]);
            i++;
        }
    }

    @Override // bi0
    public final void o(c07 c07Var) {
        l97 l97Var = (l97) c07Var;
        int i = 0;
        while (true) {
            bi0[] bi0VarArr = this.k;
            if (i >= bi0VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            boolean[] zArr = l97Var.b;
            c07[] c07VarArr = l97Var.a;
            c07 c07Var2 = zArr[i] ? ((y1c) c07VarArr[i]).a : c07VarArr[i];
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((m97) list.get(i2)).b.equals(c07Var2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            bi0VarArr[i].o(l97Var.b[i] ? ((y1c) c07VarArr[i]).a : c07VarArr[i]);
            i++;
        }
    }

    @Override // st2, bi0
    public final void q() {
        super.q();
        Arrays.fill(this.m, (Object) null);
        this.p = -1;
        this.r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // bi0
    public final void t(kz6 kz6Var) {
        this.k[0].t(kz6Var);
    }

    @Override // st2
    public final z57 u(Integer num, z57 z57Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((m97) list.get(i)).a.equals(z57Var)) {
                return ((m97) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override // st2
    public final void x(Integer num, bi0 bi0Var, h2c h2cVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = h2cVar.h();
                this.p = i;
            } else {
                int h = h2cVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new in2();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            h2c[] h2cVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i, h2cVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(bi0Var);
            h2cVarArr[num.intValue()] = h2cVar;
            if (arrayList.isEmpty()) {
                n(h2cVarArr[0]);
            }
        }
    }
}
