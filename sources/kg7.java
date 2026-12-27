// default package

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kg7 extends sv2 {
    public static final l67 s;
    public final kj0[] k;
    public final ArrayList l;
    public final awd[] m;
    public final ArrayList n;
    public final zn2 o;
    public int p;
    public long[][] q;
    public fp2 r;

    static {
        y57 y57Var = new y57();
        y57Var.b = "MergingMediaSource";
        s = y57Var.a();
    }

    public kg7(kj0... kj0VarArr) {
        zn2 zn2Var = new zn2((byte) 18);
        this.k = kj0VarArr;
        this.o = zn2Var;
        this.n = new ArrayList(Arrays.asList(kj0VarArr));
        this.p = -1;
        this.l = new ArrayList(kj0VarArr.length);
        for (int i = 0; i < kj0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new awd[kj0VarArr.length];
        this.q = new long[0][];
        u5g.b(8, "expectedKeys");
        u5g.b(2, "expectedValuesPerKey");
        wt2 c = wt2.c(8);
        vw7 vw7Var = new vw7();
        u5g.b(2, "expectedValuesPerKey");
        new ww7(c).h = vw7Var;
    }

    @Override // kj0
    public final boolean a(l67 l67Var) {
        kj0[] kj0VarArr = this.k;
        return kj0VarArr.length > 0 && kj0VarArr[0].a(l67Var);
    }

    @Override // kj0
    public final c77 c(xc7 xc7Var, t63 t63Var, long j) {
        kj0[] kj0VarArr = this.k;
        int length = kj0VarArr.length;
        c77[] c77VarArr = new c77[length];
        awd[] awdVarArr = this.m;
        int b = awdVarArr[0].b(xc7Var.a);
        for (int i = 0; i < length; i++) {
            xc7 a = xc7Var.a(awdVarArr[i].l(b));
            c77VarArr[i] = kj0VarArr[i].c(a, t63Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new jg7(a, c77VarArr[i]));
        }
        return new ig7(this.o, this.q[b], c77VarArr);
    }

    @Override // kj0
    public final l67 i() {
        kj0[] kj0VarArr = this.k;
        return kj0VarArr.length > 0 ? kj0VarArr[0].i() : s;
    }

    @Override // sv2, kj0
    public final void k() {
        fp2 fp2Var = this.r;
        if (fp2Var != null) {
            throw fp2Var;
        }
        super.k();
    }

    @Override // kj0
    public final void m(w6e w6eVar) {
        this.j = ghe.r(null);
        int i = 0;
        while (true) {
            kj0[] kj0VarArr = this.k;
            if (i >= kj0VarArr.length) {
                return;
            }
            y(Integer.valueOf(i), kj0VarArr[i]);
            i++;
        }
    }

    @Override // kj0
    public final void o(c77 c77Var) {
        ig7 ig7Var = (ig7) c77Var;
        int i = 0;
        while (true) {
            kj0[] kj0VarArr = this.k;
            if (i >= kj0VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            boolean[] zArr = ig7Var.b;
            c77[] c77VarArr = ig7Var.a;
            c77 c77Var2 = zArr[i] ? ((qvd) c77VarArr[i]).a : c77VarArr[i];
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((jg7) list.get(i2)).b.equals(c77Var2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            kj0VarArr[i].o(ig7Var.b[i] ? ((qvd) c77VarArr[i]).a : c77VarArr[i]);
            i++;
        }
    }

    @Override // sv2, kj0
    public final void q() {
        super.q();
        Arrays.fill(this.m, (Object) null);
        this.p = -1;
        this.r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // kj0
    public final void t(l67 l67Var) {
        this.k[0].t(l67Var);
    }

    @Override // sv2
    public final xc7 u(Integer num, xc7 xc7Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((jg7) list.get(i)).a.equals(xc7Var)) {
                return ((jg7) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override // sv2
    public final void x(Integer num, kj0 kj0Var, awd awdVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = awdVar.h();
                this.p = i;
            } else {
                int h = awdVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new fp2();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            awd[] awdVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i, awdVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(kj0Var);
            awdVarArr[num.intValue()] = awdVar;
            if (arrayList.isEmpty()) {
                n(awdVarArr[0]);
            }
        }
    }
}
