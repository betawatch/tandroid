// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bg8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ ag8(bg8 bg8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = bg8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        bg8 bg8Var = this.b;
        switch (b) {
            case 0:
                foa foaVar = bg8Var.d;
                if (foaVar.I) {
                    bg8Var.I = runnable;
                    foaVar.a(true);
                    break;
                }
                break;
            default:
                foa foaVar2 = bg8Var.d;
                if (foaVar2.I) {
                    bg8Var.I = runnable;
                    foaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
