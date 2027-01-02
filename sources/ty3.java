// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ty3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy3 b;

    public /* synthetic */ ty3(uy3 uy3Var, byte b) {
        this.a = b;
        this.b = uy3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uy3 uy3Var = this.b;
        switch (b) {
            case 0:
                uy3Var.f.dismiss();
                break;
            default:
                wy3 wy3Var = uy3Var.f;
                wy3Var.dismiss();
                e eVar = wy3Var.l1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    dja.u(null, 2131754428, d41.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
