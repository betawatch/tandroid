// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sk1 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk1 b;

    public /* synthetic */ sk1(wk1 wk1Var, byte b) {
        this.a = b;
        this.b = wk1Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        wk1 wk1Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                if (view instanceof jac) {
                    view.setBackgroundColor(d7c.u0(d7c.c5, wk1Var.b));
                    break;
                }
                break;
            default:
                if (view instanceof jac) {
                    jac jacVar = (jac) view;
                    jacVar.setFallbackWallpaper(jacVar.K.a.b ? null : wk1Var.w);
                    break;
                }
                break;
        }
    }
}
