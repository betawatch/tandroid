// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cw9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz0 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ cw9(jz0 jz0Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = jz0Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        jz0 jz0Var = this.b;
        switch (b) {
            case 0:
                jz0Var.dismiss();
                runnable.run();
                break;
            case 1:
                jz0Var.dismiss();
                runnable.run();
                break;
            default:
                jz0Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
