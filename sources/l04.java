// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class l04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m04 b;

    public /* synthetic */ l04(m04 m04Var, byte b) {
        this.a = b;
        this.b = m04Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m04 m04Var = this.b;
        switch (b) {
            case 0:
                m04Var.f.dismiss();
                break;
            default:
                o04 o04Var = m04Var.f;
                o04Var.dismiss();
                e eVar = o04Var.i1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    utb.x(null, 2131754428, b41.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
