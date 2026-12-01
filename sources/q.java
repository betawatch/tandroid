// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx5 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Runnable d;

    public /* synthetic */ q(hx5 hx5Var, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.b = hx5Var;
        this.c = z;
        this.d = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.d;
        boolean z = this.c;
        hx5 hx5Var = this.b;
        switch (b) {
            case 0:
                hx5Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                hx5Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
