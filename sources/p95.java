// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class p95 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yq7 b;

    public /* synthetic */ p95(yq7 yq7Var, byte b) {
        this.a = b;
        this.b = yq7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        yq7 yq7Var = this.b;
        switch (b) {
            case 0:
                yq7Var.dismiss();
                break;
            default:
                yq7Var.dismiss();
                break;
        }
    }
}
