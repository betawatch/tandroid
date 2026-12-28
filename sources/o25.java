// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o25 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s25 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ o25(s25 s25Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = s25Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        s25 s25Var = this.b;
        switch (b) {
            case 0:
                s25Var.c(runnable);
                break;
            default:
                s25Var.c(runnable);
                break;
        }
    }
}
