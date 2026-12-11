// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fs0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ps0 b;

    public /* synthetic */ fs0(ps0 ps0Var, byte b) {
        this.a = b;
        this.b = ps0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        ps0 ps0Var = this.b;
        switch (b) {
            case 0:
                zna znaVar = ps0Var.a0;
                zdb zdbVar = ps0Var.a;
                znaVar.a(zdbVar == null ? "" : zdbVar.E);
                break;
            default:
                ps0Var.a0.b(ps0Var.a.E);
                break;
        }
    }
}
