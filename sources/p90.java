// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p90 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz8 b;

    public /* synthetic */ p90(dz8 dz8Var, byte b) {
        this.a = b;
        this.b = dz8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        dz8 dz8Var = this.b;
        switch (b) {
            case 0:
                dz8Var.b(true);
                break;
            case 1:
                dz8Var.b(true);
                break;
            case 2:
                dz8Var.b(true);
                break;
            default:
                dz8Var.b(true);
                break;
        }
    }
}
