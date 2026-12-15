// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jb5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tb5 b;

    public /* synthetic */ jb5(tb5 tb5Var, byte b) {
        this.a = b;
        this.b = tb5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        tb5 tb5Var = this.b;
        switch (b) {
            case 0:
                if (!tb5Var.a() && !tb5Var.d) {
                    tb5Var.d = false;
                    if (!tb5Var.f) {
                        tb5Var.f = true;
                        tb5Var.b.c();
                    }
                    if (!tb5Var.e) {
                        tb5Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!tb5Var.a() && !tb5Var.d) {
                    tb5Var.d = false;
                    if (!tb5Var.f) {
                        tb5Var.f = true;
                        tb5Var.b.c();
                    }
                    if (!tb5Var.e) {
                        tb5Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
