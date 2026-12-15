// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i15 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m15 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ i15(m15 m15Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = m15Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        m15 m15Var = this.b;
        switch (b) {
            case 0:
                m15Var.c(runnable);
                break;
            default:
                m15Var.c(runnable);
                break;
        }
    }
}
