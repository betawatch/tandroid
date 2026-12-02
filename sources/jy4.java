// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny4 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ jy4(ny4 ny4Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ny4Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ny4 ny4Var = this.b;
        switch (b) {
            case 0:
                ny4Var.c(runnable);
                break;
            default:
                ny4Var.c(runnable);
                break;
        }
    }
}
