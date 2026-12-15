// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n15 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r15 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ n15(r15 r15Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = r15Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        r15 r15Var = this.b;
        switch (b) {
            case 0:
                r15Var.c(runnable);
                break;
            default:
                r15Var.c(runnable);
                break;
        }
    }
}
