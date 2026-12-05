// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av1 implements ckc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bjb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ly0 d;

    public /* synthetic */ av1(ly0 ly0Var, bjb bjbVar, View view, byte b) {
        this.a = b;
        this.d = ly0Var;
        this.b = bjbVar;
        this.c = view;
    }

    @Override // ckc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        uib uibVar = null;
        View view = this.c;
        bjb bjbVar = this.b;
        ly0 ly0Var = this.d;
        switch (b) {
            case 0:
                fv1 fv1Var = (fv1) ly0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    pl.e3(new kk1(fv1Var, l, (byte) 23));
                    fv1Var.dismiss();
                    bjbVar.Y(null);
                } else {
                    if ((view instanceof ila) && view.isAttachedToWindow()) {
                        uibVar = wib.b((ila) view);
                    }
                    bjbVar.Y(uibVar);
                }
                pl.e3(runnable);
                break;
            default:
                d2b d2bVar = (d2b) ly0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    pl.e3(new r3a(d2bVar, l2, (byte) 29));
                    bjbVar.Y(null);
                    g0b g0bVar = d2bVar.Q2;
                    if (g0bVar != null) {
                        g0bVar.dismiss();
                        d2bVar.Q2 = null;
                    }
                } else {
                    if ((view instanceof ila) && view.isAttachedToWindow()) {
                        uibVar = wib.b((ila) view);
                    }
                    bjbVar.Y(uibVar);
                }
                pl.e3(runnable2);
                break;
        }
    }
}
