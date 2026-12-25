// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class s65 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w65 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ s65(w65 w65Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = w65Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        w65 w65Var = this.b;
        switch (b) {
            case 0:
                w65Var.c(runnable);
                break;
            default:
                w65Var.c(runnable);
                break;
        }
    }
}
