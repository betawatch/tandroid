// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ag5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg5 b;

    public /* synthetic */ ag5(lg5 lg5Var, byte b) {
        this.a = b;
        this.b = lg5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        lg5 lg5Var = this.b;
        switch (b) {
            case 0:
                if (!lg5Var.a() && !lg5Var.d) {
                    lg5Var.d = false;
                    if (!lg5Var.f) {
                        lg5Var.f = true;
                        lg5Var.b.c();
                    }
                    if (!lg5Var.e) {
                        lg5Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!lg5Var.a() && !lg5Var.d) {
                    lg5Var.d = false;
                    if (!lg5Var.f) {
                        lg5Var.f = true;
                        lg5Var.b.c();
                    }
                    if (!lg5Var.e) {
                        lg5Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
