// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class oa5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ya5 b;

    public /* synthetic */ oa5(ya5 ya5Var, byte b) {
        this.a = b;
        this.b = ya5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ya5 ya5Var = this.b;
        switch (b) {
            case 0:
                if (!ya5Var.a() && !ya5Var.d) {
                    ya5Var.d = false;
                    if (!ya5Var.f) {
                        ya5Var.f = true;
                        ya5Var.b.c();
                    }
                    if (!ya5Var.e) {
                        ya5Var.a.dismiss();
                        break;
                    }
                }
                break;
            default:
                if (!ya5Var.a() && !ya5Var.d) {
                    ya5Var.d = false;
                    if (!ya5Var.f) {
                        ya5Var.f = true;
                        ya5Var.b.c();
                    }
                    if (!ya5Var.e) {
                        ya5Var.a.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
