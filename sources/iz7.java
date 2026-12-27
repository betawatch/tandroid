// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k08 b;

    public /* synthetic */ iz7(k08 k08Var, byte b) {
        this.a = b;
        this.b = k08Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        k08 k08Var = this.b;
        switch (b) {
            case 0:
                k08Var.k1();
                break;
            default:
                k08Var.finishPreviewFragment();
                break;
        }
    }
}
