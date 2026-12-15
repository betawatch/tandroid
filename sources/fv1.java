// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv1 implements umc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ulb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ vy0 d;

    public /* synthetic */ fv1(vy0 vy0Var, ulb ulbVar, View view, byte b) {
        this.a = b;
        this.d = vy0Var;
        this.b = ulbVar;
        this.c = view;
    }

    @Override // umc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        nlb nlbVar = null;
        View view = this.c;
        ulb ulbVar = this.b;
        vy0 vy0Var = this.d;
        switch (b) {
            case 0:
                kv1 kv1Var = (kv1) vy0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.f3(new hk1(kv1Var, l, (byte) 22));
                    kv1Var.dismiss();
                    ulbVar.Y(null);
                } else {
                    if ((view instanceof wna) && view.isAttachedToWindow()) {
                        nlbVar = plb.b((wna) view);
                    }
                    ulbVar.Y(nlbVar);
                }
                bm.f3(runnable);
                break;
            default:
                s4b s4bVar = (s4b) vy0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.f3(new ara(s4bVar, l2, (byte) 10));
                    ulbVar.Y(null);
                    r2b r2bVar = s4bVar.U2;
                    if (r2bVar != null) {
                        r2bVar.dismiss();
                        s4bVar.U2 = null;
                    }
                } else {
                    if ((view instanceof wna) && view.isAttachedToWindow()) {
                        nlbVar = plb.b((wna) view);
                    }
                    ulbVar.Y(nlbVar);
                }
                bm.f3(runnable2);
                break;
        }
    }
}
