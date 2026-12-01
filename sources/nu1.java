// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nu1 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vgb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ yx0 d;

    public /* synthetic */ nu1(yx0 yx0Var, vgb vgbVar, View view, byte b) {
        this.a = b;
        this.d = yx0Var;
        this.b = vgbVar;
        this.c = view;
    }

    @Override // shc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        ogb ogbVar = null;
        View view = this.c;
        vgb vgbVar = this.b;
        yx0 yx0Var = this.d;
        switch (b) {
            case 0:
                su1 su1Var = (su1) yx0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    gl.d3(new xj1(su1Var, l, (byte) 23));
                    su1Var.dismiss();
                    vgbVar.Y(null);
                } else {
                    if ((view instanceof mja) && view.isAttachedToWindow()) {
                        ogbVar = qgb.b((mja) view);
                    }
                    vgbVar.Y(ogbVar);
                }
                gl.d3(runnable);
                break;
            default:
                xza xzaVar = (xza) yx0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    gl.d3(new vba(xzaVar, l2, (byte) 18));
                    vgbVar.Y(null);
                    aya ayaVar = xzaVar.Q2;
                    if (ayaVar != null) {
                        ayaVar.dismiss();
                        xzaVar.Q2 = null;
                    }
                } else {
                    if ((view instanceof mja) && view.isAttachedToWindow()) {
                        ogbVar = qgb.b((mja) view);
                    }
                    vgbVar.Y(ogbVar);
                }
                gl.d3(runnable2);
                break;
        }
    }
}
