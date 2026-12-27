// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p65 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t65 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ p65(t65 t65Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = t65Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        t65 t65Var = this.b;
        switch (b) {
            case 0:
                t65Var.c(runnable);
                break;
            default:
                t65Var.c(runnable);
                break;
        }
    }
}
