// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r80 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy8 b;

    public /* synthetic */ r80(uy8 uy8Var, byte b) {
        this.a = b;
        this.b = uy8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        uy8 uy8Var = this.b;
        switch (b) {
            case 0:
                uy8Var.b(true);
                break;
            case 1:
                uy8Var.b(true);
                break;
            case 2:
                uy8Var.b(true);
                break;
            default:
                uy8Var.b(true);
                break;
        }
    }
}
