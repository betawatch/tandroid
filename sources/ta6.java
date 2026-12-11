// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bb6 b;

    public /* synthetic */ ta6(bb6 bb6Var, byte b) {
        this.a = b;
        this.b = bb6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        bb6 bb6Var = this.b;
        switch (b) {
            case 0:
                o8 o8Var = bb6Var.s;
                if (o8Var != null) {
                    o8Var.d(true);
                }
                bb6Var.r.a();
                break;
            case 1:
                bb6Var.g();
                break;
            case 2:
                o8 o8Var2 = bb6Var.s;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                bb6Var.d();
                break;
            default:
                bb6Var.r.f();
                break;
        }
    }
}
