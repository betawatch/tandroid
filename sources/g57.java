// default package

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class g57 extends is2 {
    public static final dv6 s;
    public final sh0[] k;
    public final ArrayList l;
    public final cvb[] m;
    public final ArrayList n;
    public final vi7 o;
    public int p;
    public long[][] q;
    public dm2 r;

    static {
        qu6 qu6Var = new qu6();
        qu6Var.a = "MergingMediaSource";
        s = qu6Var.a();
    }

    public g57(sh0... sh0VarArr) {
        vi7 vi7Var = new vi7((byte) 17);
        this.k = sh0VarArr;
        this.o = vi7Var;
        this.n = new ArrayList(Arrays.asList(sh0VarArr));
        this.p = -1;
        this.l = new ArrayList(sh0VarArr.length);
        for (int i = 0; i < sh0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new cvb[sh0VarArr.length];
        this.q = new long[0][];
        qzd.b(8, "expectedKeys");
        qzd.b(2, "expectedValuesPerKey");
        rq2 c = rq2.c(8);
        jl7 jl7Var = new jl7();
        qzd.b(2, "expectedValuesPerKey");
        new kl7(c).h = jl7Var;
    }

    @Override // sh0
    public final boolean a(dv6 dv6Var) {
        sh0[] sh0VarArr = this.k;
        return sh0VarArr.length > 0 && sh0VarArr[0].a(dv6Var);
    }

    @Override // sh0
    public final vv6 c(s17 s17Var, oz6 oz6Var, long j) {
        sh0[] sh0VarArr = this.k;
        int length = sh0VarArr.length;
        vv6[] vv6VarArr = new vv6[length];
        cvb[] cvbVarArr = this.m;
        int b = cvbVarArr[0].b(s17Var.a);
        for (int i = 0; i < length; i++) {
            s17 a = s17Var.a(cvbVarArr[i].l(b));
            vv6VarArr[i] = sh0VarArr[i].c(a, oz6Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new f57(a, vv6VarArr[i]));
        }
        return new e57(this.o, this.q[b], vv6VarArr);
    }

    @Override // sh0
    public final dv6 i() {
        sh0[] sh0VarArr = this.k;
        return sh0VarArr.length > 0 ? sh0VarArr[0].i() : s;
    }

    @Override // is2, sh0
    public final void k() {
        dm2 dm2Var = this.r;
        if (dm2Var != null) {
            throw dm2Var;
        }
        super.k();
    }

    @Override // sh0
    public final void m(w5c w5cVar) {
        this.j = ifc.q(null);
        int i = 0;
        while (true) {
            sh0[] sh0VarArr = this.k;
            if (i >= sh0VarArr.length) {
                return;
            }
            y(Integer.valueOf(i), sh0VarArr[i]);
            i++;
        }
    }

    @Override // sh0
    public final void o(vv6 vv6Var) {
        e57 e57Var = (e57) vv6Var;
        int i = 0;
        while (true) {
            sh0[] sh0VarArr = this.k;
            if (i >= sh0VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            boolean[] zArr = e57Var.b;
            vv6[] vv6VarArr = e57Var.a;
            vv6 vv6Var2 = zArr[i] ? ((tub) vv6VarArr[i]).a : vv6VarArr[i];
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((f57) list.get(i2)).b.equals(vv6Var2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            sh0VarArr[i].o(e57Var.b[i] ? ((tub) vv6VarArr[i]).a : vv6VarArr[i]);
            i++;
        }
    }

    @Override // is2, sh0
    public final void q() {
        super.q();
        Arrays.fill(this.m, (Object) null);
        this.p = -1;
        this.r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // sh0
    public final void t(dv6 dv6Var) {
        this.k[0].t(dv6Var);
    }

    @Override // is2
    public final s17 u(Integer num, s17 s17Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((f57) list.get(i)).a.equals(s17Var)) {
                return ((f57) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override // is2
    public final void x(Integer num, sh0 sh0Var, cvb cvbVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = cvbVar.h();
                this.p = i;
            } else {
                int h = cvbVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new dm2();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            cvb[] cvbVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i, cvbVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(sh0Var);
            cvbVarArr[num.intValue()] = cvbVar;
            if (arrayList.isEmpty()) {
                n(cvbVarArr[0]);
            }
        }
    }
}
