// default package

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class n67 {
    public final uo8 a;
    public final tc3 b;
    public final oa4 f;
    public final ic3 i;
    public final cpb j;
    public boolean l;
    public esa k = new esa();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public n67(oa4 oa4Var, ic3 ic3Var, cpb cpbVar, uo8 uo8Var, tc3 tc3Var) {
        this.a = uo8Var;
        this.b = tc3Var;
        this.f = oa4Var;
        this.i = ic3Var;
        this.j = cpbVar;
    }

    public final cne a(int i, ArrayList arrayList, esa esaVar) {
        if (!arrayList.isEmpty()) {
            this.k = esaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                m67 m67Var = (m67) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    m67 m67Var2 = (m67) arrayList2.get(i2 - 1);
                    m67Var.d = m67Var2.a.o.e.o() + m67Var2.d;
                    m67Var.e = false;
                    m67Var.c.clear();
                } else {
                    m67Var.d = 0;
                    m67Var.e = false;
                    m67Var.c.clear();
                }
                int o = m67Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((m67) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, m67Var);
                this.e.put(m67Var.b, m67Var);
                if (this.l) {
                    e(m67Var);
                    if (this.d.isEmpty()) {
                        this.h.add(m67Var);
                    } else {
                        l67 l67Var = (l67) this.g.get(m67Var);
                        if (l67Var != null) {
                            l67Var.a.d(l67Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final cne b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return cne.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            m67 m67Var = (m67) arrayList.get(i2);
            m67Var.d = i;
            i += m67Var.a.o.e.o();
        }
        return new dp8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            m67 m67Var = (m67) it.next();
            if (m67Var.c.isEmpty()) {
                l67 l67Var = (l67) this.g.get(m67Var);
                if (l67Var != null) {
                    l67Var.a.d(l67Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(m67 m67Var) {
        if (m67Var.e && m67Var.c.isEmpty()) {
            l67 l67Var = (l67) this.g.remove(m67Var);
            l67Var.getClass();
            k67 k67Var = l67Var.c;
            ri0 ri0Var = l67Var.a;
            ri0Var.p(l67Var.b);
            ri0Var.s(k67Var);
            ri0Var.r(k67Var);
            this.h.remove(m67Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [b67, g67] */
    public final void e(m67 m67Var) {
        gs6 gs6Var = m67Var.a;
        ?? r1 = new b67() { // from class: g67
            @Override // b67
            public final void a(ri0 ri0Var, cne cneVar) {
                cpb cpbVar = n67.this.f.h;
                cpbVar.i(2);
                cpbVar.j(22);
            }
        };
        k67 k67Var = new k67(this, m67Var);
        this.g.put(m67Var, new l67(gs6Var, r1, k67Var));
        Handler handler = new Handler(t7f.B(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) gs6Var.c.d;
        d67 d67Var = new d67();
        d67Var.a = handler;
        d67Var.b = k67Var;
        copyOnWriteArrayList.add(d67Var);
        Handler handler2 = new Handler(t7f.B(), null);
        CopyOnWriteArrayList copyOnWriteArrayList2 = gs6Var.d.c;
        av3 av3Var = new av3();
        av3Var.a = handler2;
        av3Var.b = k67Var;
        copyOnWriteArrayList2.add(av3Var);
        gs6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            m67 m67Var = (m67) arrayList.remove(i3);
            this.e.remove(m67Var.b);
            int i4 = -m67Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((m67) arrayList.get(i5)).d += i4;
            }
            m67Var.e = true;
            if (this.l) {
                d(m67Var);
            }
        }
    }
}
