// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f54 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g54 b;

    public /* synthetic */ f54(g54 g54Var, byte b) {
        this.a = b;
        this.b = g54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g54 g54Var = this.b;
        switch (b) {
            case 0:
                g54Var.f.dismiss();
                break;
            default:
                i54 i54Var = g54Var.f;
                i54Var.dismiss();
                e eVar = i54Var.l1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    ayb.v(null, 2131754428, x51.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
