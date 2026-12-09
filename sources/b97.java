// default package

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class b97 extends ht2 {
    public static final yy6 s;
    public final ai0[] k;
    public final ArrayList l;
    public final o0c[] m;
    public final ArrayList n;
    public final um7 o;
    public int p;
    public long[][] q;
    public wm2 r;

    static {
        ly6 ly6Var = new ly6();
        ly6Var.a = "MergingMediaSource";
        s = ly6Var.a();
    }

    public b97(ai0... ai0VarArr) {
        um7 um7Var = new um7((byte) 17);
        this.k = ai0VarArr;
        this.o = um7Var;
        this.n = new ArrayList(Arrays.asList(ai0VarArr));
        this.p = -1;
        this.l = new ArrayList(ai0VarArr.length);
        for (int i = 0; i < ai0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new o0c[ai0VarArr.length];
        this.q = new long[0][];
        s5e.b(8, "expectedKeys");
        s5e.b(2, "expectedValuesPerKey");
        lr2 c = lr2.c(8);
        ep7 ep7Var = new ep7();
        s5e.b(2, "expectedValuesPerKey");
        new fp7(c).h = ep7Var;
    }

    @Override // ai0
    public final boolean a(yy6 yy6Var) {
        ai0[] ai0VarArr = this.k;
        return ai0VarArr.length > 0 && ai0VarArr[0].a(yy6Var);
    }

    @Override // ai0
    public final qz6 c(n57 n57Var, j37 j37Var, long j) {
        ai0[] ai0VarArr = this.k;
        int length = ai0VarArr.length;
        qz6[] qz6VarArr = new qz6[length];
        o0c[] o0cVarArr = this.m;
        int b = o0cVarArr[0].b(n57Var.a);
        for (int i = 0; i < length; i++) {
            n57 a = n57Var.a(o0cVarArr[i].l(b));
            qz6VarArr[i] = ai0VarArr[i].c(a, j37Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new a97(a, qz6VarArr[i]));
        }
        return new z87(this.o, this.q[b], qz6VarArr);
    }

    @Override // ai0
    public final yy6 i() {
        ai0[] ai0VarArr = this.k;
        return ai0VarArr.length > 0 ? ai0VarArr[0].i() : s;
    }

    @Override // ht2, ai0
    public final void k() {
        wm2 wm2Var = this.r;
        if (wm2Var != null) {
            throw wm2Var;
        }
        super.k();
    }

    @Override // ai0
    public final void m(hbc hbcVar) {
        this.j = wkc.q(null);
        int i = 0;
        while (true) {
            ai0[] ai0VarArr = this.k;
            if (i >= ai0VarArr.length) {
                return;
            }
            y(Integer.valueOf(i), ai0VarArr[i]);
            i++;
        }
    }

    @Override // ai0
    public final void o(qz6 qz6Var) {
        z87 z87Var = (z87) qz6Var;
        int i = 0;
        while (true) {
            ai0[] ai0VarArr = this.k;
            if (i >= ai0VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            boolean[] zArr = z87Var.b;
            qz6[] qz6VarArr = z87Var.a;
            qz6 qz6Var2 = zArr[i] ? ((f0c) qz6VarArr[i]).a : qz6VarArr[i];
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((a97) list.get(i2)).b.equals(qz6Var2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            ai0VarArr[i].o(z87Var.b[i] ? ((f0c) qz6VarArr[i]).a : qz6VarArr[i]);
            i++;
        }
    }

    @Override // ht2, ai0
    public final void q() {
        super.q();
        Arrays.fill(this.m, (Object) null);
        this.p = -1;
        this.r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // ai0
    public final void t(yy6 yy6Var) {
        this.k[0].t(yy6Var);
    }

    @Override // ht2
    public final n57 u(Integer num, n57 n57Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((a97) list.get(i)).a.equals(n57Var)) {
                return ((a97) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override // ht2
    public final void x(Integer num, ai0 ai0Var, o0c o0cVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = o0cVar.h();
                this.p = i;
            } else {
                int h = o0cVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new wm2();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            o0c[] o0cVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i, o0cVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(ai0Var);
            o0cVarArr[num.intValue()] = o0cVar;
            if (arrayList.isEmpty()) {
                n(o0cVarArr[0]);
            }
        }
    }
}
