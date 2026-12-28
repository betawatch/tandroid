// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ km8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ jm8(km8 km8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = km8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        km8 km8Var = this.b;
        switch (b) {
            case 0:
                vta vtaVar = km8Var.d;
                if (vtaVar.L) {
                    km8Var.L = runnable;
                    vtaVar.a(true);
                    break;
                }
                break;
            default:
                vta vtaVar2 = km8Var.d;
                if (vtaVar2.L) {
                    km8Var.L = runnable;
                    vtaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
