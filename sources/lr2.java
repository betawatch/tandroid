// default package

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class lr2 extends rg0 {
    public final HashMap i = new HashMap();
    public Handler j;

    @Override // rg0
    public final void e() {
        for (kr2 kr2Var : this.i.values()) {
            kr2Var.a.d(kr2Var.b);
        }
    }

    @Override // rg0
    public final void g() {
        for (kr2 kr2Var : this.i.values()) {
            kr2Var.a.f(kr2Var.b);
        }
    }

    @Override // rg0
    public void k() {
        Iterator it = this.i.values().iterator();
        while (it.hasNext()) {
            ((kr2) it.next()).a.k();
        }
    }

    @Override // rg0
    public void q() {
        HashMap hashMap = this.i;
        for (kr2 kr2Var : hashMap.values()) {
            rg0 rg0Var = kr2Var.a;
            jr2 jr2Var = kr2Var.c;
            rg0Var.p(kr2Var.b);
            rg0Var.s(jr2Var);
            rg0Var.r(jr2Var);
        }
        hashMap.clear();
    }

    public abstract z07 u(Integer num, z07 z07Var);

    public abstract void x(Integer num, rg0 rg0Var, qub qubVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [a17, ir2] */
    public final void y(final Integer num, rg0 rg0Var) {
        HashMap hashMap = this.i;
        yye.f(!hashMap.containsKey(num));
        ?? r1 = new a17() { // from class: ir2
            @Override // a17
            public final void a(rg0 rg0Var2, qub qubVar) {
                lr2.this.x(num, rg0Var2, qubVar);
            }
        };
        jr2 jr2Var = new jr2(this, num);
        hashMap.put(num, new kr2(rg0Var, r1, jr2Var));
        Handler handler = this.j;
        handler.getClass();
        rg0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) rg0Var.c.d;
        c17 c17Var = new c17();
        c17Var.a = handler;
        c17Var.b = jr2Var;
        copyOnWriteArrayList.add(c17Var);
        Handler handler2 = this.j;
        handler2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = rg0Var.d.c;
        vr3 vr3Var = new vr3();
        vr3Var.a = handler2;
        vr3Var.b = jr2Var;
        copyOnWriteArrayList2.add(vr3Var);
        ki8 ki8Var = this.g;
        ki8Var.getClass();
        ua3 ua3Var = this.h;
        ua3Var.getClass();
        rg0Var.l(r1, ki8Var, ua3Var);
        if (this.b.isEmpty()) {
            rg0Var.d(r1);
        }
    }

    public long v(long j, Integer num) {
        return j;
    }

    public int w(int i, Integer num) {
        return i;
    }
}
