// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uu8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ tu8(uu8 uu8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = uu8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        uu8 uu8Var = this.b;
        switch (b) {
            case 0:
                w4b w4bVar = uu8Var.d;
                if (w4bVar.L) {
                    uu8Var.L = runnable;
                    w4bVar.a(true);
                    break;
                }
                break;
            default:
                w4b w4bVar2 = uu8Var.d;
                if (w4bVar2.L) {
                    uu8Var.L = runnable;
                    w4bVar2.a(true);
                    break;
                }
                break;
        }
    }
}
