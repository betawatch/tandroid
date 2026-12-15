// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ um8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ tm8(um8 um8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = um8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        um8 um8Var = this.b;
        switch (b) {
            case 0:
                lva lvaVar = um8Var.d;
                if (lvaVar.I) {
                    um8Var.I = runnable;
                    lvaVar.a(true);
                    break;
                }
                break;
            default:
                lva lvaVar2 = um8Var.d;
                if (lvaVar2.I) {
                    um8Var.I = runnable;
                    lvaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
