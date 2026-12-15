// default package

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class q97 extends st2 {
    public static final nz6 s;
    public final bi0[] k;
    public final ArrayList l;
    public final l2c[] m;
    public final ArrayList n;
    public final kn7 o;
    public int p;
    public long[][] q;
    public in2 r;

    static {
        az6 az6Var = new az6();
        az6Var.a = "MergingMediaSource";
        s = az6Var.a();
    }

    public q97(bi0... bi0VarArr) {
        kn7 kn7Var = new kn7((byte) 17);
        this.k = bi0VarArr;
        this.o = kn7Var;
        this.n = new ArrayList(Arrays.asList(bi0VarArr));
        this.p = -1;
        this.l = new ArrayList(bi0VarArr.length);
        for (int i = 0; i < bi0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new l2c[bi0VarArr.length];
        this.q = new long[0][];
        w7e.b(8, "expectedKeys");
        w7e.b(2, "expectedValuesPerKey");
        wr2 c = wr2.c(8);
        tp7 tp7Var = new tp7();
        w7e.b(2, "expectedValuesPerKey");
        new up7(c).h = tp7Var;
    }

    @Override // bi0
    public final boolean a(nz6 nz6Var) {
        bi0[] bi0VarArr = this.k;
        return bi0VarArr.length > 0 && bi0VarArr[0].a(nz6Var);
    }

    @Override // bi0
    public final f07 c(c67 c67Var, y37 y37Var, long j) {
        bi0[] bi0VarArr = this.k;
        int length = bi0VarArr.length;
        f07[] f07VarArr = new f07[length];
        l2c[] l2cVarArr = this.m;
        int b = l2cVarArr[0].b(c67Var.a);
        for (int i = 0; i < length; i++) {
            c67 a = c67Var.a(l2cVarArr[i].l(b));
            f07VarArr[i] = bi0VarArr[i].c(a, y37Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new p97(a, f07VarArr[i]));
        }
        return new o97(this.o, this.q[b], f07VarArr);
    }

    @Override // bi0
    public final nz6 i() {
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
    public final void m(fdc fdcVar) {
        this.j = smc.q(null);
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
    public final void o(f07 f07Var) {
        o97 o97Var = (o97) f07Var;
        int i = 0;
        while (true) {
            bi0[] bi0VarArr = this.k;
            if (i >= bi0VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            boolean[] zArr = o97Var.b;
            f07[] f07VarArr = o97Var.a;
            f07 f07Var2 = zArr[i] ? ((c2c) f07VarArr[i]).a : f07VarArr[i];
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((p97) list.get(i2)).b.equals(f07Var2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            bi0VarArr[i].o(o97Var.b[i] ? ((c2c) f07VarArr[i]).a : f07VarArr[i]);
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
    public final void t(nz6 nz6Var) {
        this.k[0].t(nz6Var);
    }

    @Override // st2
    public final c67 u(Integer num, c67 c67Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((p97) list.get(i)).a.equals(c67Var)) {
                return ((p97) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override // st2
    public final void x(Integer num, bi0 bi0Var, l2c l2cVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = l2cVar.h();
                this.p = i;
            } else {
                int h = l2cVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new in2();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            l2c[] l2cVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i, l2cVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(bi0Var);
            l2cVarArr[num.intValue()] = l2cVar;
            if (arrayList.isEmpty()) {
                n(l2cVarArr[0]);
            }
        }
    }
}
