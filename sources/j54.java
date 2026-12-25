// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class j54 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k54 b;

    public /* synthetic */ j54(k54 k54Var, byte b) {
        this.a = b;
        this.b = k54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k54 k54Var = this.b;
        switch (b) {
            case 0:
                k54Var.f.dismiss();
                break;
            default:
                m54 m54Var = k54Var.f;
                m54Var.dismiss();
                e eVar = m54Var.l1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    bxb.v(null, 2131754428, b61.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
