// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qw1 implements nhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lvb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ d01 d;

    public /* synthetic */ qw1(d01 d01Var, lvb lvbVar, View view, byte b) {
        this.a = b;
        this.d = d01Var;
        this.b = lvbVar;
        this.c = view;
    }

    @Override // nhe
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        fvb fvbVar = null;
        View view = this.c;
        lvb lvbVar = this.b;
        d01 d01Var = this.d;
        switch (b) {
            case 0:
                vw1 vw1Var = (vw1) d01Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    an.h3(new xk1(vw1Var, l, (byte) 24));
                    vw1Var.dismiss();
                    lvbVar.Y(null);
                } else {
                    if ((view instanceof exa) && view.isAttachedToWindow()) {
                        fvbVar = hvb.b((exa) view);
                    }
                    lvbVar.Y(fvbVar);
                }
                an.h3(runnable);
                break;
            default:
                geb gebVar = (geb) d01Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    an.h3(new jbb(gebVar, l2, (byte) 0));
                    lvbVar.Y(null);
                    ecb ecbVar = gebVar.a3;
                    if (ecbVar != null) {
                        ecbVar.dismiss();
                        gebVar.a3 = null;
                    }
                } else {
                    if ((view instanceof exa) && view.isAttachedToWindow()) {
                        fvbVar = hvb.b((exa) view);
                    }
                    lvbVar.Y(fvbVar);
                }
                an.h3(runnable2);
                break;
        }
    }
}
