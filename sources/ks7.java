// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ks7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt7 b;

    public /* synthetic */ ks7(nt7 nt7Var, byte b) {
        this.a = b;
        this.b = nt7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                nt7Var.g1();
                break;
            default:
                nt7Var.finishPreviewFragment();
                break;
        }
    }
}
