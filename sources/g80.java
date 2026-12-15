// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g80 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bs8 b;

    public /* synthetic */ g80(bs8 bs8Var, byte b) {
        this.a = b;
        this.b = bs8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bs8 bs8Var = this.b;
        switch (b) {
            case 0:
                bs8Var.b(true);
                break;
            case 1:
                bs8Var.b(true);
                break;
            case 2:
                bs8Var.b(true);
                break;
            default:
                bs8Var.b(true);
                break;
        }
    }
}
