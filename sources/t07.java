// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class t07 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d17 b;

    public /* synthetic */ t07(d17 d17Var, byte b) {
        this.a = b;
        this.b = d17Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        d17 d17Var = this.b;
        switch (b) {
            case 0:
                d17Var.dismiss();
                break;
            default:
                if (d17Var.r.g()) {
                    d17Var.f.getClass();
                    r17.j(2);
                }
                d17Var.dismiss();
                break;
        }
    }
}
