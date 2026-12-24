// default package

import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u15 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y15 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ u15(y15 y15Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = y15Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        y15 y15Var = this.b;
        switch (b) {
            case 0:
                y15Var.c(runnable);
                break;
            default:
                y15Var.c(runnable);
                break;
        }
    }
}
