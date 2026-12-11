// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pl8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ql8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ pl8(ql8 ql8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ql8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ql8 ql8Var = this.b;
        switch (b) {
            case 0:
                zta ztaVar = ql8Var.d;
                if (ztaVar.I) {
                    ql8Var.I = runnable;
                    ztaVar.a(true);
                    break;
                }
                break;
            default:
                zta ztaVar2 = ql8Var.d;
                if (ztaVar2.I) {
                    ql8Var.I = runnable;
                    ztaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
