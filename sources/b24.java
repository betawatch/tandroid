// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b24 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c24 b;

    public /* synthetic */ b24(c24 c24Var, byte b) {
        this.a = b;
        this.b = c24Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c24 c24Var = this.b;
        switch (b) {
            case 0:
                c24Var.f.dismiss();
                break;
            default:
                e24 e24Var = c24Var.f;
                e24Var.dismiss();
                e eVar = e24Var.l1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    emb.w(null, 2131754428, u41.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
