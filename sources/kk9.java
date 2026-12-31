// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class kk9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy0 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ kk9(sy0 sy0Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = sy0Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        sy0 sy0Var = this.b;
        switch (b) {
            case 0:
                sy0Var.dismiss();
                runnable.run();
                break;
            case 1:
                sy0Var.dismiss();
                runnable.run();
                break;
            default:
                sy0Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
