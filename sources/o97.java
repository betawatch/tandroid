// default package

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class o97 extends st2 {
    public static final lz6 s;
    public final bi0[] k;
    public final ArrayList l;
    public final j2c[] m;
    public final ArrayList n;
    public final in7 o;
    public int p;
    public long[][] q;
    public in2 r;

    static {
        yy6 yy6Var = new yy6();
        yy6Var.a = "MergingMediaSource";
        s = yy6Var.a();
    }

    public o97(bi0... bi0VarArr) {
        in7 in7Var = new in7((byte) 17);
        this.k = bi0VarArr;
        this.o = in7Var;
        this.n = new ArrayList(Arrays.asList(bi0VarArr));
        this.p = -1;
        this.l = new ArrayList(bi0VarArr.length);
        for (int i = 0; i < bi0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new j2c[bi0VarArr.length];
        this.q = new long[0][];
        u7e.b(8, "expectedKeys");
        u7e.b(2, "expectedValuesPerKey");
        wr2 c = wr2.c(8);
        rp7 rp7Var = new rp7();
        u7e.b(2, "expectedValuesPerKey");
        new sp7(c).h = rp7Var;
    }

    @Override // bi0
    public final boolean a(lz6 lz6Var) {
        bi0[] bi0VarArr = this.k;
        return bi0VarArr.length > 0 && bi0VarArr[0].a(lz6Var);
    }

    @Override // bi0
    public final d07 c(a67 a67Var, w37 w37Var, long j) {
        bi0[] bi0VarArr = this.k;
        int length = bi0VarArr.length;
        d07[] d07VarArr = new d07[length];
        j2c[] j2cVarArr = this.m;
        int b = j2cVarArr[0].b(a67Var.a);
        for (int i = 0; i < length; i++) {
            a67 a = a67Var.a(j2cVarArr[i].l(b));
            d07VarArr[i] = bi0VarArr[i].c(a, w37Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new n97(a, d07VarArr[i]));
        }
        return new m97(this.o, this.q[b], d07VarArr);
    }

    @Override // bi0
    public final lz6 i() {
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
    public final void m(ddc ddcVar) {
        this.j = pmc.q(null);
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
    public final void o(d07 d07Var) {
        m97 m97Var = (m97) d07Var;
        int i = 0;
        while (true) {
            bi0[] bi0VarArr = this.k;
            if (i >= bi0VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            boolean[] zArr = m97Var.b;
            d07[] d07VarArr = m97Var.a;
            d07 d07Var2 = zArr[i] ? ((a2c) d07VarArr[i]).a : d07VarArr[i];
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((n97) list.get(i2)).b.equals(d07Var2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            bi0VarArr[i].o(m97Var.b[i] ? ((a2c) d07VarArr[i]).a : d07VarArr[i]);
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
    public final void t(lz6 lz6Var) {
        this.k[0].t(lz6Var);
    }

    @Override // st2
    public final a67 u(Integer num, a67 a67Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((n97) list.get(i)).a.equals(a67Var)) {
                return ((n97) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override // st2
    public final void x(Integer num, bi0 bi0Var, j2c j2cVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = j2cVar.h();
                this.p = i;
            } else {
                int h = j2cVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new in2();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            j2c[] j2cVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i, j2cVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(bi0Var);
            j2cVarArr[num.intValue()] = j2cVar;
            if (arrayList.isEmpty()) {
                n(j2cVarArr[0]);
            }
        }
    }
}
