// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy3 b;

    public /* synthetic */ uy3(vy3 vy3Var, byte b) {
        this.a = b;
        this.b = vy3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vy3 vy3Var = this.b;
        switch (b) {
            case 0:
                vy3Var.f.dismiss();
                break;
            default:
                xy3 xy3Var = vy3Var.f;
                xy3Var.dismiss();
                e eVar = xy3Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    irb.y(null, 2131754428, e31.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
