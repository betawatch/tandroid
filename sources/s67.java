// default package

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class s67 extends or2 {
    public static final ww6 s;
    public final li0[] k;
    public final ArrayList l;
    public final zye[] m;
    public final ArrayList n;
    public final fk7 o;
    public int p;
    public long[][] q;
    public el2 r;

    static {
        kw6 kw6Var = new kw6();
        kw6Var.b = "MergingMediaSource";
        s = kw6Var.a();
    }

    public s67(li0... li0VarArr) {
        fk7 fk7Var = new fk7((byte) 18);
        this.k = li0VarArr;
        this.o = fk7Var;
        this.n = new ArrayList(Arrays.asList(li0VarArr));
        this.p = -1;
        this.l = new ArrayList(li0VarArr.length);
        for (int i = 0; i < li0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new zye[li0VarArr.length];
        this.q = new long[0][];
        knh.b(8, "expectedKeys");
        knh.b(2, "expectedValuesPerKey");
        sp2 c = sp2.c(8);
        qm7 qm7Var = new qm7();
        knh.b(2, "expectedValuesPerKey");
        new rm7(c).h = qm7Var;
    }

    @Override // li0
    public final boolean a(ww6 ww6Var) {
        li0[] li0VarArr = this.k;
        return li0VarArr.length > 0 && li0VarArr[0].a(ww6Var);
    }

    @Override // li0
    public final px6 c(k37 k37Var, oh2 oh2Var, long j) {
        li0[] li0VarArr = this.k;
        int length = li0VarArr.length;
        px6[] px6VarArr = new px6[length];
        zye[] zyeVarArr = this.m;
        int b = zyeVarArr[0].b(k37Var.a);
        for (int i = 0; i < length; i++) {
            k37 a = k37Var.a(zyeVarArr[i].l(b));
            px6VarArr[i] = li0VarArr[i].c(a, oh2Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new r67(a, px6VarArr[i]));
        }
        return new q67(this.o, this.q[b], px6VarArr);
    }

    @Override // li0
    public final ww6 i() {
        li0[] li0VarArr = this.k;
        return li0VarArr.length > 0 ? li0VarArr[0].i() : s;
    }

    @Override // or2, li0
    public final void k() {
        el2 el2Var = this.r;
        if (el2Var != null) {
            throw el2Var;
        }
        super.k();
    }

    @Override // li0
    public final void m(l9f l9fVar) {
        this.j = pjf.r(null);
        int i = 0;
        while (true) {
            li0[] li0VarArr = this.k;
            if (i >= li0VarArr.length) {
                return;
            }
            y(Integer.valueOf(i), li0VarArr[i]);
            i++;
        }
    }

    @Override // li0
    public final void o(px6 px6Var) {
        q67 q67Var = (q67) px6Var;
        int i = 0;
        while (true) {
            li0[] li0VarArr = this.k;
            if (i >= li0VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            boolean[] zArr = q67Var.b;
            px6[] px6VarArr = q67Var.a;
            px6 px6Var2 = zArr[i] ? ((pye) px6VarArr[i]).a : px6VarArr[i];
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((r67) list.get(i2)).b.equals(px6Var2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            li0VarArr[i].o(q67Var.b[i] ? ((pye) px6VarArr[i]).a : px6VarArr[i]);
            i++;
        }
    }

    @Override // or2, li0
    public final void q() {
        super.q();
        Arrays.fill(this.m, (Object) null);
        this.p = -1;
        this.r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // li0
    public final void t(ww6 ww6Var) {
        this.k[0].t(ww6Var);
    }

    @Override // or2
    public final k37 u(Integer num, k37 k37Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((r67) list.get(i)).a.equals(k37Var)) {
                return ((r67) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override // or2
    public final void x(Integer num, li0 li0Var, zye zyeVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = zyeVar.h();
                this.p = i;
            } else {
                int h = zyeVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new el2();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            zye[] zyeVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i, zyeVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(li0Var);
            zyeVarArr[num.intValue()] = zyeVar;
            if (arrayList.isEmpty()) {
                n(zyeVarArr[0]);
            }
        }
    }
}
