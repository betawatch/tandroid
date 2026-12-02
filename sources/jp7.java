// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq7 b;

    public /* synthetic */ jp7(hq7 hq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                hq7Var.f1();
                break;
            default:
                hq7Var.finishPreviewFragment();
                break;
        }
    }
}
