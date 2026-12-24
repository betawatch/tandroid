// default package

import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lo8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ lo8(mo8 mo8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = mo8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        mo8 mo8Var = this.b;
        switch (b) {
            case 0:
                mxa mxaVar = mo8Var.d;
                if (mxaVar.I) {
                    mo8Var.I = runnable;
                    mxaVar.a(true);
                    break;
                }
                break;
            default:
                mxa mxaVar2 = mo8Var.d;
                if (mxaVar2.I) {
                    mo8Var.I = runnable;
                    mxaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
