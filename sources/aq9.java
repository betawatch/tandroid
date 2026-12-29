// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class aq9 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz0 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ aq9(dz0 dz0Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = dz0Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        dz0 dz0Var = this.b;
        switch (b) {
            case 0:
                dz0Var.dismiss();
                runnable.run();
                break;
            case 1:
                dz0Var.dismiss();
                runnable.run();
                break;
            default:
                dz0Var.dismiss();
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
