// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k15 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o15 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ k15(o15 o15Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = o15Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        o15 o15Var = this.b;
        switch (b) {
            case 0:
                o15Var.c(runnable);
                break;
            default:
                o15Var.c(runnable);
                break;
        }
    }
}
