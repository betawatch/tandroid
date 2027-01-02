// default package

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class p17 {
    public final yi8 a;
    public final aa3 b;
    public final w64 f;
    public final p93 i;
    public final reb j;
    public boolean l;
    public jia k = new jia();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public p17(w64 w64Var, p93 p93Var, reb rebVar, yi8 yi8Var, aa3 aa3Var) {
        this.a = yi8Var;
        this.b = aa3Var;
        this.f = w64Var;
        this.i = p93Var;
        this.j = rebVar;
    }

    public final dze a(int i, ArrayList arrayList, jia jiaVar) {
        if (!arrayList.isEmpty()) {
            this.k = jiaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                o17 o17Var = (o17) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    o17 o17Var2 = (o17) arrayList2.get(i2 - 1);
                    o17Var.d = o17Var2.a.o.e.o() + o17Var2.d;
                    o17Var.e = false;
                    o17Var.c.clear();
                } else {
                    o17Var.d = 0;
                    o17Var.e = false;
                    o17Var.c.clear();
                }
                int o = o17Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((o17) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, o17Var);
                this.e.put(o17Var.b, o17Var);
                if (this.l) {
                    e(o17Var);
                    if (this.d.isEmpty()) {
                        this.h.add(o17Var);
                    } else {
                        n17 n17Var = (n17) this.g.get(o17Var);
                        if (n17Var != null) {
                            n17Var.a.d(n17Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final dze b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return dze.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            o17 o17Var = (o17) arrayList.get(i2);
            o17Var.d = i;
            i += o17Var.a.o.e.o();
        }
        return new hj8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            o17 o17Var = (o17) it.next();
            if (o17Var.c.isEmpty()) {
                n17 n17Var = (n17) this.g.get(o17Var);
                if (n17Var != null) {
                    n17Var.a.d(n17Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(o17 o17Var) {
        if (o17Var.e && o17Var.c.isEmpty()) {
            n17 n17Var = (n17) this.g.remove(o17Var);
            n17Var.getClass();
            m17 m17Var = n17Var.c;
            ki0 ki0Var = n17Var.a;
            ki0Var.p(n17Var.b);
            ki0Var.s(m17Var);
            ki0Var.r(m17Var);
            this.h.remove(o17Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [d17, i17] */
    public final void e(o17 o17Var) {
        mn6 mn6Var = o17Var.a;
        ?? r1 = new d17() { // from class: i17
            @Override // d17
            public final void a(ki0 ki0Var, dze dzeVar) {
                reb rebVar = p17.this.f.h;
                rebVar.i(2);
                rebVar.j(22);
            }
        };
        m17 m17Var = new m17(this, o17Var);
        this.g.put(o17Var, new n17(mn6Var, r1, m17Var));
        Handler handler = new Handler(ojf.B(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) mn6Var.c.d;
        f17 f17Var = new f17();
        f17Var.a = handler;
        f17Var.b = m17Var;
        copyOnWriteArrayList.add(f17Var);
        Handler handler2 = new Handler(ojf.B(), null);
        CopyOnWriteArrayList copyOnWriteArrayList2 = mn6Var.d.c;
        bs3 bs3Var = new bs3();
        bs3Var.a = handler2;
        bs3Var.b = m17Var;
        copyOnWriteArrayList2.add(bs3Var);
        mn6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            o17 o17Var = (o17) arrayList.remove(i3);
            this.e.remove(o17Var.b);
            int i4 = -o17Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((o17) arrayList.get(i5)).d += i4;
            }
            o17Var.e = true;
            if (this.l) {
                d(o17Var);
            }
        }
    }
}
