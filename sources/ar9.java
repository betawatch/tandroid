// default package

import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ar9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ry0 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ ar9(ry0 ry0Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ry0Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ry0 ry0Var = this.b;
        switch (b) {
            case 0:
                ry0Var.dismiss();
                runnable.run();
                break;
            case 1:
                ry0Var.dismiss();
                runnable.run();
                break;
            default:
                ry0Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
