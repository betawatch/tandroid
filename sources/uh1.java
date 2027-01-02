// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh1 implements sjf {
    public final /* synthetic */ mi1 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;

    public /* synthetic */ uh1(mi1 mi1Var, int i, View view) {
        this.a = mi1Var;
        this.b = i;
        this.c = view;
    }

    @Override // sjf
    public final void a(Object obj, Object obj2, Object obj3) {
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        kxc kxcVar = (kxc) obj3;
        mi1 mi1Var = this.a;
        int i = mi1Var.Y;
        int i2 = this.b;
        if (i2 == i) {
            mi1Var.n = l.longValue();
            mi1Var.p1(true);
        } else if (i2 == mi1Var.g0) {
            mi1Var.x = l.longValue();
            mi1Var.q1();
        } else if (i2 == mi1Var.j0) {
            if (l.longValue() == 0) {
                mi1Var.H = null;
            } else if (kxcVar != null) {
                ztb q0 = rd7.q0(kxcVar);
                if (num != null) {
                    q0.flags |= 1;
                    q0.until = num.intValue();
                }
                mi1Var.H = q0;
                mi1Var.s = -1;
                mi1Var.x = 0L;
            } else {
                ytb ytbVar = new ytb();
                ytbVar.document_id = l.longValue();
                if (num != null) {
                    ytbVar.flags |= 1;
                    ytbVar.until = num.intValue();
                }
                mi1Var.H = ytbVar;
            }
            mi1Var.q1();
        }
        mi1Var.m1(true);
        ((bi1) this.c).c(l.longValue(), kxcVar != null, true);
        mi1Var.o1(true);
    }
}
