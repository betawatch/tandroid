// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oy7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz7 b;

    public /* synthetic */ oy7(pz7 pz7Var, byte b) {
        this.a = b;
        this.b = pz7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        pz7 pz7Var = this.b;
        switch (b) {
            case 0:
                pz7Var.n1();
                break;
            default:
                pz7Var.finishPreviewFragment();
                break;
        }
    }
}
