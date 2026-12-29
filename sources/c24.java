// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class c24 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d24 b;

    public /* synthetic */ c24(d24 d24Var, byte b) {
        this.a = b;
        this.b = d24Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d24 d24Var = this.b;
        switch (b) {
            case 0:
                d24Var.f.dismiss();
                break;
            default:
                f24 f24Var = d24Var.f;
                f24Var.dismiss();
                e eVar = f24Var.l1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    mob.w(null, 2131754428, v41.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
