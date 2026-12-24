// default package

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class sa7 extends qt2 {
    public static final p07 s;
    public final bi0[] k;
    public final ArrayList l;
    public final y4c[] m;
    public final ArrayList n;
    public final mo7 o;
    public int p;
    public long[][] q;
    public gn2 r;

    static {
        c07 c07Var = new c07();
        c07Var.a = "MergingMediaSource";
        s = c07Var.a();
    }

    public sa7(bi0... bi0VarArr) {
        mo7 mo7Var = new mo7((byte) 17);
        this.k = bi0VarArr;
        this.o = mo7Var;
        this.n = new ArrayList(Arrays.asList(bi0VarArr));
        this.p = -1;
        this.l = new ArrayList(bi0VarArr.length);
        for (int i = 0; i < bi0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new y4c[bi0VarArr.length];
        this.q = new long[0][];
        uae.b(8, "expectedKeys");
        uae.b(2, "expectedValuesPerKey");
        ur2 c = ur2.c(8);
        vq7 vq7Var = new vq7();
        uae.b(2, "expectedValuesPerKey");
        new wq7(c).h = vq7Var;
    }

    @Override // bi0
    public final boolean a(p07 p07Var) {
        bi0[] bi0VarArr = this.k;
        return bi0VarArr.length > 0 && bi0VarArr[0].a(p07Var);
    }

    @Override // bi0
    public final h17 c(f77 f77Var, ue3 ue3Var, long j) {
        bi0[] bi0VarArr = this.k;
        int length = bi0VarArr.length;
        h17[] h17VarArr = new h17[length];
        y4c[] y4cVarArr = this.m;
        int b = y4cVarArr[0].b(f77Var.a);
        for (int i = 0; i < length; i++) {
            f77 a = f77Var.a(y4cVarArr[i].l(b));
            h17VarArr[i] = bi0VarArr[i].c(a, ue3Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new ra7(a, h17VarArr[i]));
        }
        return new qa7(this.o, this.q[b], h17VarArr);
    }

    @Override // bi0
    public final p07 i() {
        bi0[] bi0VarArr = this.k;
        return bi0VarArr.length > 0 ? bi0VarArr[0].i() : s;
    }

    @Override // qt2, bi0
    public final void k() {
        gn2 gn2Var = this.r;
        if (gn2Var != null) {
            throw gn2Var;
        }
        super.k();
    }

    @Override // bi0
    public final void m(ufc ufcVar) {
        this.j = spc.q(null);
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
    public final void o(h17 h17Var) {
        qa7 qa7Var = (qa7) h17Var;
        int i = 0;
        while (true) {
            bi0[] bi0VarArr = this.k;
            if (i >= bi0VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            boolean[] zArr = qa7Var.b;
            h17[] h17VarArr = qa7Var.a;
            h17 h17Var2 = zArr[i] ? ((p4c) h17VarArr[i]).a : h17VarArr[i];
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((ra7) list.get(i2)).b.equals(h17Var2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            bi0VarArr[i].o(qa7Var.b[i] ? ((p4c) h17VarArr[i]).a : h17VarArr[i]);
            i++;
        }
    }

    @Override // qt2, bi0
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
    public final void t(p07 p07Var) {
        this.k[0].t(p07Var);
    }

    @Override // qt2
    public final f77 u(Integer num, f77 f77Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((ra7) list.get(i)).a.equals(f77Var)) {
                return ((ra7) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override // qt2
    public final void x(Integer num, bi0 bi0Var, y4c y4cVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = y4cVar.h();
                this.p = i;
            } else {
                int h = y4cVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new gn2();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            y4c[] y4cVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i, y4cVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(bi0Var);
            y4cVarArr[num.intValue()] = y4cVar;
            if (arrayList.isEmpty()) {
                n(y4cVarArr[0]);
            }
        }
    }
}
