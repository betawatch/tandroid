// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx4 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ nx4(rx4 rx4Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = rx4Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        rx4 rx4Var = this.b;
        switch (b) {
            case 0:
                rx4Var.c(runnable);
                break;
            default:
                rx4Var.c(runnable);
                break;
        }
    }
}
