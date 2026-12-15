// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv1 implements nmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nlb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ vy0 d;

    public /* synthetic */ fv1(vy0 vy0Var, nlb nlbVar, View view, byte b) {
        this.a = b;
        this.d = vy0Var;
        this.b = nlbVar;
        this.c = view;
    }

    @Override // nmc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        glb glbVar = null;
        View view = this.c;
        nlb nlbVar = this.b;
        vy0 vy0Var = this.d;
        switch (b) {
            case 0:
                kv1 kv1Var = (kv1) vy0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.f3(new hk1(kv1Var, l, (byte) 22));
                    kv1Var.dismiss();
                    nlbVar.Y(null);
                } else {
                    if ((view instanceof tna) && view.isAttachedToWindow()) {
                        glbVar = ilb.b((tna) view);
                    }
                    nlbVar.Y(glbVar);
                }
                bm.f3(runnable);
                break;
            default:
                p4b p4bVar = (p4b) vy0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.f3(new hra(p4bVar, l2, (byte) 9));
                    nlbVar.Y(null);
                    o2b o2bVar = p4bVar.U2;
                    if (o2bVar != null) {
                        o2bVar.dismiss();
                        p4bVar.U2 = null;
                    }
                } else {
                    if ((view instanceof tna) && view.isAttachedToWindow()) {
                        glbVar = ilb.b((tna) view);
                    }
                    nlbVar.Y(glbVar);
                }
                bm.f3(runnable2);
                break;
        }
    }
}
