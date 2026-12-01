// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy4 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ ky4(oy4 oy4Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = oy4Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        oy4 oy4Var = this.b;
        switch (b) {
            case 0:
                oy4Var.c(runnable);
                break;
            default:
                oy4Var.c(runnable);
                break;
        }
    }
}
