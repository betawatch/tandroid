// default package

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class m67 extends fs2 {
    public static final iw6 s;
    public final ch0[] k;
    public final ArrayList l;
    public final exb[] m;
    public final ArrayList n;
    public final dk7 o;
    public int p;
    public long[][] q;
    public zl2 r;

    static {
        vv6 vv6Var = new vv6();
        vv6Var.a = "MergingMediaSource";
        s = vv6Var.a();
    }

    public m67(ch0... ch0VarArr) {
        dk7 dk7Var = new dk7((byte) 17);
        this.k = ch0VarArr;
        this.o = dk7Var;
        this.n = new ArrayList(Arrays.asList(ch0VarArr));
        this.p = -1;
        this.l = new ArrayList(ch0VarArr.length);
        for (int i = 0; i < ch0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new exb[ch0VarArr.length];
        this.q = new long[0][];
        f2e.b(8, "expectedKeys");
        f2e.b(2, "expectedValuesPerKey");
        oq2 c = oq2.c(8);
        qm7 qm7Var = new qm7();
        f2e.b(2, "expectedValuesPerKey");
        new rm7(c).h = qm7Var;
    }

    @Override // ch0
    public final boolean a(iw6 iw6Var) {
        ch0[] ch0VarArr = this.k;
        return ch0VarArr.length > 0 && ch0VarArr[0].a(iw6Var);
    }

    @Override // ch0
    public final bx6 c(y27 y27Var, u07 u07Var, long j) {
        ch0[] ch0VarArr = this.k;
        int length = ch0VarArr.length;
        bx6[] bx6VarArr = new bx6[length];
        exb[] exbVarArr = this.m;
        int b = exbVarArr[0].b(y27Var.a);
        for (int i = 0; i < length; i++) {
            y27 a = y27Var.a(exbVarArr[i].l(b));
            bx6VarArr[i] = ch0VarArr[i].c(a, u07Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new l67(a, bx6VarArr[i]));
        }
        return new k67(this.o, this.q[b], bx6VarArr);
    }

    @Override // ch0
    public final iw6 i() {
        ch0[] ch0VarArr = this.k;
        return ch0VarArr.length > 0 ? ch0VarArr[0].i() : s;
    }

    @Override // fs2, ch0
    public final void k() {
        zl2 zl2Var = this.r;
        if (zl2Var != null) {
            throw zl2Var;
        }
        super.k();
    }

    @Override // ch0
    public final void m(a8c a8cVar) {
        this.j = mhc.q(null);
        int i = 0;
        while (true) {
            ch0[] ch0VarArr = this.k;
            if (i >= ch0VarArr.length) {
                return;
            }
            y(Integer.valueOf(i), ch0VarArr[i]);
            i++;
        }
    }

    @Override // ch0
    public final void o(bx6 bx6Var) {
        k67 k67Var = (k67) bx6Var;
        int i = 0;
        while (true) {
            ch0[] ch0VarArr = this.k;
            if (i >= ch0VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            boolean[] zArr = k67Var.b;
            bx6[] bx6VarArr = k67Var.a;
            bx6 bx6Var2 = zArr[i] ? ((vwb) bx6VarArr[i]).a : bx6VarArr[i];
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((l67) list.get(i2)).b.equals(bx6Var2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            ch0VarArr[i].o(k67Var.b[i] ? ((vwb) bx6VarArr[i]).a : bx6VarArr[i]);
            i++;
        }
    }

    @Override // fs2, ch0
    public final void q() {
        super.q();
        Arrays.fill(this.m, (Object) null);
        this.p = -1;
        this.r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // ch0
    public final void t(iw6 iw6Var) {
        this.k[0].t(iw6Var);
    }

    @Override // fs2
    public final y27 u(Integer num, y27 y27Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((l67) list.get(i)).a.equals(y27Var)) {
                return ((l67) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override // fs2
    public final void x(Integer num, ch0 ch0Var, exb exbVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = exbVar.h();
                this.p = i;
            } else {
                int h = exbVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new zl2();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            exb[] exbVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i, exbVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(ch0Var);
            exbVarArr[num.intValue()] = exbVar;
            if (arrayList.isEmpty()) {
                n(exbVarArr[0]);
            }
        }
    }
}
