// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ tt8(ut8 ut8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ut8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ut8 ut8Var = this.b;
        switch (b) {
            case 0:
                x3b x3bVar = ut8Var.d;
                if (x3bVar.L) {
                    ut8Var.L = runnable;
                    x3bVar.a(true);
                    break;
                }
                break;
            default:
                x3b x3bVar2 = ut8Var.d;
                if (x3bVar2.L) {
                    ut8Var.L = runnable;
                    x3bVar2.a(true);
                    break;
                }
                break;
        }
    }
}
