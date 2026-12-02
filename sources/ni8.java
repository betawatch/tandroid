// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oi8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ ni8(oi8 oi8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = oi8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        oi8 oi8Var = this.b;
        switch (b) {
            case 0:
                uqa uqaVar = oi8Var.d;
                if (uqaVar.I) {
                    oi8Var.I = runnable;
                    uqaVar.a(true);
                    break;
                }
                break;
            default:
                uqa uqaVar2 = oi8Var.d;
                if (uqaVar2.I) {
                    oi8Var.I = runnable;
                    uqaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
