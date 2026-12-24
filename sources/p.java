// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g76 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Runnable d;

    public /* synthetic */ p(g76 g76Var, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.b = g76Var;
        this.c = z;
        this.d = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.d;
        boolean z = this.c;
        g76 g76Var = this.b;
        switch (b) {
            case 0:
                g76Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                g76Var.v();
                if (!z && runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
