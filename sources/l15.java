// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l15 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p15 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ l15(p15 p15Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = p15Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        p15 p15Var = this.b;
        switch (b) {
            case 0:
                p15Var.c(runnable);
                break;
            default:
                p15Var.c(runnable);
                break;
        }
    }
}
