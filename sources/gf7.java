// default package

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gf7 extends xu2 {
    public static final g57 s;
    public final ni0[] k;
    public final ArrayList l;
    public final uac[] m;
    public final ArrayList n;
    public final en2 o;
    public int p;
    public long[][] q;
    public lo2 r;

    static {
        t47 t47Var = new t47();
        t47Var.b = "MergingMediaSource";
        s = t47Var.a();
    }

    public gf7(ni0... ni0VarArr) {
        en2 en2Var = new en2((byte) 18);
        this.k = ni0VarArr;
        this.o = en2Var;
        this.n = new ArrayList(Arrays.asList(ni0VarArr));
        this.p = -1;
        this.l = new ArrayList(ni0VarArr.length);
        for (int i = 0; i < ni0VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new uac[ni0VarArr.length];
        this.q = new long[0][];
        sje.b(8, "expectedKeys");
        sje.b(2, "expectedValuesPerKey");
        bt2 c = bt2.c(8);
        ov7 ov7Var = new ov7();
        sje.b(2, "expectedValuesPerKey");
        new pv7(c).h = ov7Var;
    }

    @Override // ni0
    public final boolean a(g57 g57Var) {
        ni0[] ni0VarArr = this.k;
        return ni0VarArr.length > 0 && ni0VarArr[0].a(g57Var);
    }

    @Override // ni0
    public final x57 c(sb7 sb7Var, re3 re3Var, long j) {
        ni0[] ni0VarArr = this.k;
        int length = ni0VarArr.length;
        x57[] x57VarArr = new x57[length];
        uac[] uacVarArr = this.m;
        int b = uacVarArr[0].b(sb7Var.a);
        for (int i = 0; i < length; i++) {
            sb7 a = sb7Var.a(uacVarArr[i].l(b));
            x57VarArr[i] = ni0VarArr[i].c(a, re3Var, j - this.q[b][i]);
            ((List) this.l.get(i)).add(new ff7(a, x57VarArr[i]));
        }
        return new ef7(this.o, this.q[b], x57VarArr);
    }

    @Override // ni0
    public final g57 i() {
        ni0[] ni0VarArr = this.k;
        return ni0VarArr.length > 0 ? ni0VarArr[0].i() : s;
    }

    @Override // xu2, ni0
    public final void k() {
        lo2 lo2Var = this.r;
        if (lo2Var != null) {
            throw lo2Var;
        }
        super.k();
    }

    @Override // ni0
    public final void m(olc olcVar) {
        this.j = ovc.r(null);
        int i = 0;
        while (true) {
            ni0[] ni0VarArr = this.k;
            if (i >= ni0VarArr.length) {
                return;
            }
            y(Integer.valueOf(i), ni0VarArr[i]);
            i++;
        }
    }

    @Override // ni0
    public final void o(x57 x57Var) {
        ef7 ef7Var = (ef7) x57Var;
        int i = 0;
        while (true) {
            ni0[] ni0VarArr = this.k;
            if (i >= ni0VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            boolean[] zArr = ef7Var.b;
            x57[] x57VarArr = ef7Var.a;
            x57 x57Var2 = zArr[i] ? ((kac) x57VarArr[i]).a : x57VarArr[i];
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((ff7) list.get(i2)).b.equals(x57Var2)) {
                    list.remove(i2);
                    break;
                }
                i2++;
            }
            ni0VarArr[i].o(ef7Var.b[i] ? ((kac) x57VarArr[i]).a : x57VarArr[i]);
            i++;
        }
    }

    @Override // xu2, ni0
    public final void q() {
        super.q();
        Arrays.fill(this.m, (Object) null);
        this.p = -1;
        this.r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // ni0
    public final void t(g57 g57Var) {
        this.k[0].t(g57Var);
    }

    @Override // xu2
    public final sb7 u(Integer num, sb7 sb7Var) {
        int intValue = num.intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(intValue);
        for (int i = 0; i < list.size(); i++) {
            if (((ff7) list.get(i)).a.equals(sb7Var)) {
                return ((ff7) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override // xu2
    public final void x(Integer num, ni0 ni0Var, uac uacVar) {
        int i;
        if (this.r == null) {
            if (this.p == -1) {
                i = uacVar.h();
                this.p = i;
            } else {
                int h = uacVar.h();
                int i2 = this.p;
                if (h != i2) {
                    this.r = new lo2();
                    return;
                }
                i = i2;
            }
            int length = this.q.length;
            uac[] uacVarArr = this.m;
            if (length == 0) {
                this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i, uacVarArr.length);
            }
            ArrayList arrayList = this.n;
            arrayList.remove(ni0Var);
            uacVarArr[num.intValue()] = uacVar;
            if (arrayList.isEmpty()) {
                n(uacVarArr[0]);
            }
        }
    }
}
