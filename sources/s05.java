// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s05 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w05 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ s05(w05 w05Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = w05Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        w05 w05Var = this.b;
        switch (b) {
            case 0:
                w05Var.c(runnable);
                break;
            default:
                w05Var.c(runnable);
                break;
        }
    }
}
