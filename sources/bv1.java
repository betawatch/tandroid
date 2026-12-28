// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bv1 implements a8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ dz0 d;

    public /* synthetic */ bv1(dz0 dz0Var, xjb xjbVar, View view, byte b) {
        this.a = b;
        this.d = dz0Var;
        this.b = xjbVar;
        this.c = view;
    }

    @Override // a8f
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        qjb qjbVar = null;
        View view = this.c;
        xjb xjbVar = this.b;
        dz0 dz0Var = this.d;
        switch (b) {
            case 0:
                gv1 gv1Var = (gv1) dz0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    nm.h3(new nj1(gv1Var, l, (byte) 24));
                    gv1Var.dismiss();
                    xjbVar.Y(null);
                } else {
                    if ((view instanceof uma) && view.isAttachedToWindow()) {
                        qjbVar = sjb.b((uma) view);
                    }
                    xjbVar.Y(qjbVar);
                }
                nm.h3(runnable);
                break;
            default:
                c3b c3bVar = (c3b) dz0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    nm.h3(new mda(c3bVar, l2, (byte) 26));
                    xjbVar.Y(null);
                    c1b c1bVar = c3bVar.a3;
                    if (c1bVar != null) {
                        c1bVar.dismiss();
                        c3bVar.a3 = null;
                    }
                } else {
                    if ((view instanceof uma) && view.isAttachedToWindow()) {
                        qjbVar = sjb.b((uma) view);
                    }
                    xjbVar.Y(qjbVar);
                }
                nm.h3(runnable2);
                break;
        }
    }
}
