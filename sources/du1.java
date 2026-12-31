// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class du1 implements vjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ neb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ sy0 d;

    public /* synthetic */ du1(sy0 sy0Var, neb nebVar, View view, byte b) {
        this.a = b;
        this.d = sy0Var;
        this.b = nebVar;
        this.c = view;
    }

    @Override // vjf
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        heb hebVar = null;
        View view = this.c;
        neb nebVar = this.b;
        sy0 sy0Var = this.d;
        switch (b) {
            case 0:
                fu1 fu1Var = (fu1) sy0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    pm.h3(new xi1(fu1Var, l, (byte) 24));
                    fu1Var.dismiss();
                    nebVar.Y(null);
                } else {
                    if ((view instanceof eia) && view.isAttachedToWindow()) {
                        hebVar = jeb.b((eia) view);
                    }
                    nebVar.Y(hebVar);
                }
                pm.h3(runnable);
                break;
            default:
                zxa zxaVar = (zxa) sy0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    pm.h3(new jua((Object) zxaVar, (Object) l2, (byte) 2));
                    nebVar.Y(null);
                    v vVar = zxaVar.a3;
                    if (vVar != null) {
                        vVar.dismiss();
                        zxaVar.a3 = null;
                    }
                } else {
                    if ((view instanceof eia) && view.isAttachedToWindow()) {
                        hebVar = jeb.b((eia) view);
                    }
                    nebVar.Y(hebVar);
                }
                pm.h3(runnable2);
                break;
        }
    }
}
