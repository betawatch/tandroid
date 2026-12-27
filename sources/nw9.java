// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nw9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d01 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ nw9(d01 d01Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = d01Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        d01 d01Var = this.b;
        switch (b) {
            case 0:
                d01Var.dismiss();
                runnable.run();
                break;
            case 1:
                d01Var.dismiss();
                runnable.run();
                break;
            default:
                d01Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
