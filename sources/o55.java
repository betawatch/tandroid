// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class o55 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s55 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ o55(s55 s55Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = s55Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        s55 s55Var = this.b;
        switch (b) {
            case 0:
                s55Var.c(runnable);
                break;
            default:
                s55Var.c(runnable);
                break;
        }
    }
}
