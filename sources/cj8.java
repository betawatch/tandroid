// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ cj8(dj8 dj8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = dj8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        dj8 dj8Var = this.b;
        switch (b) {
            case 0:
                jra jraVar = dj8Var.d;
                if (jraVar.I) {
                    dj8Var.I = runnable;
                    jraVar.a(true);
                    break;
                }
                break;
            default:
                jra jraVar2 = dj8Var.d;
                if (jraVar2.I) {
                    dj8Var.I = runnable;
                    jraVar2.a(true);
                    break;
                }
                break;
        }
    }
}
