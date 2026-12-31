// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai1 implements tjf {
    public final /* synthetic */ ti1 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;

    public /* synthetic */ ai1(ti1 ti1Var, int i, View view) {
        this.a = ti1Var;
        this.b = i;
        this.c = view;
    }

    @Override // tjf
    public final void a(Object obj, Object obj2, Object obj3) {
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        nxc nxcVar = (nxc) obj3;
        ti1 ti1Var = this.a;
        int i = ti1Var.Y;
        int i2 = this.b;
        if (i2 == i) {
            ti1Var.n = l.longValue();
            ti1Var.p1(true);
        } else if (i2 == ti1Var.g0) {
            ti1Var.x = l.longValue();
            ti1Var.q1();
        } else if (i2 == ti1Var.j0) {
            if (l.longValue() == 0) {
                ti1Var.H = null;
            } else if (nxcVar != null) {
                twb q0 = gg7.q0(nxcVar);
                if (num != null) {
                    q0.flags |= 1;
                    q0.until = num.intValue();
                }
                ti1Var.H = q0;
                ti1Var.s = -1;
                ti1Var.x = 0L;
            } else {
                swb swbVar = new swb();
                swbVar.document_id = l.longValue();
                if (num != null) {
                    swbVar.flags |= 1;
                    swbVar.until = num.intValue();
                }
                ti1Var.H = swbVar;
            }
            ti1Var.q1();
        }
        ti1Var.m1(true);
        ((ii1) this.c).c(l.longValue(), nxcVar != null, true);
        ti1Var.o1(true);
    }
}
