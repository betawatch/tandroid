// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r65 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t65 b;

    public /* synthetic */ r65(t65 t65Var, byte b) {
        this.a = b;
        this.b = t65Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        t65 t65Var = this.b;
        switch (b) {
            case 0:
                t65Var.c(null);
                break;
            default:
                t65Var.d();
                break;
        }
    }
}
