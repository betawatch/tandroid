// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l54 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m54 b;

    public /* synthetic */ l54(m54 m54Var, byte b) {
        this.a = b;
        this.b = m54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m54 m54Var = this.b;
        switch (b) {
            case 0:
                m54Var.f.dismiss();
                break;
            default:
                o54 o54Var = m54Var.f;
                o54Var.dismiss();
                e eVar = o54Var.l1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    xyb.v(null, 2131754428, d61.b0(eVar), null);
                    break;
                }
                break;
        }
    }
}
