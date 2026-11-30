// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sw4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ww4 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ sw4(ww4 ww4Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = ww4Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        ww4 ww4Var = this.b;
        switch (b) {
            case 0:
                ww4Var.c(runnable);
                break;
            default:
                ww4Var.c(runnable);
                break;
        }
    }
}
