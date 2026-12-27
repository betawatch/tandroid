// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p90 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d09 b;

    public /* synthetic */ p90(d09 d09Var, byte b) {
        this.a = b;
        this.b = d09Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        d09 d09Var = this.b;
        switch (b) {
            case 0:
                d09Var.b(true);
                break;
            case 1:
                d09Var.b(true);
                break;
            case 2:
                d09Var.b(true);
                break;
            default:
                d09Var.b(true);
                break;
        }
    }
}
