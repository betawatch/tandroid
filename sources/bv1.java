// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class bv1 implements rbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rlb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ dz0 d;

    public /* synthetic */ bv1(dz0 dz0Var, rlb rlbVar, View view, byte b) {
        this.a = b;
        this.d = dz0Var;
        this.b = rlbVar;
        this.c = view;
    }

    @Override // rbf
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        llb llbVar = null;
        View view = this.c;
        rlb rlbVar = this.b;
        dz0 dz0Var = this.d;
        switch (b) {
            case 0:
                gv1 gv1Var = (gv1) dz0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    nm.h3(new oj1(gv1Var, l, (byte) 24));
                    gv1Var.dismiss();
                    rlbVar.Y(null);
                } else {
                    if ((view instanceof qoa) && view.isAttachedToWindow()) {
                        llbVar = nlb.b((qoa) view);
                    }
                    rlbVar.Y(llbVar);
                }
                nm.h3(runnable);
                break;
            default:
                v4b v4bVar = (v4b) dz0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    nm.h3(new o1b(v4bVar, l2, (byte) 1));
                    rlbVar.Y(null);
                    v2b v2bVar = v4bVar.a3;
                    if (v2bVar != null) {
                        v2bVar.dismiss();
                        v4bVar.a3 = null;
                    }
                } else {
                    if ((view instanceof qoa) && view.isAttachedToWindow()) {
                        llbVar = nlb.b((qoa) view);
                    }
                    rlbVar.Y(llbVar);
                }
                nm.h3(runnable2);
                break;
        }
    }
}
