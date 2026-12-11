// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gv1 implements ukc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bkb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ vy0 d;

    public /* synthetic */ gv1(vy0 vy0Var, bkb bkbVar, View view, byte b) {
        this.a = b;
        this.d = vy0Var;
        this.b = bkbVar;
        this.c = view;
    }

    @Override // ukc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        ujb ujbVar = null;
        View view = this.c;
        bkb bkbVar = this.b;
        vy0 vy0Var = this.d;
        switch (b) {
            case 0:
                lv1 lv1Var = (lv1) vy0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    am.f3(new ek1(lv1Var, l, (byte) 24));
                    lv1Var.dismiss();
                    bkbVar.Y(null);
                } else {
                    if ((view instanceof jma) && view.isAttachedToWindow()) {
                        ujbVar = wjb.b((jma) view);
                    }
                    bkbVar.Y(ujbVar);
                }
                am.f3(runnable);
                break;
            default:
                d3b d3bVar = (d3b) vy0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    am.f3(new zpa(d3bVar, l2, (byte) 8));
                    bkbVar.Y(null);
                    e1b e1bVar = d3bVar.U2;
                    if (e1bVar != null) {
                        e1bVar.dismiss();
                        d3bVar.U2 = null;
                    }
                } else {
                    if ((view instanceof jma) && view.isAttachedToWindow()) {
                        ujbVar = wjb.b((jma) view);
                    }
                    bkbVar.Y(ujbVar);
                }
                am.f3(runnable2);
                break;
        }
    }
}
