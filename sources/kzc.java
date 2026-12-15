// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ozc b;

    public /* synthetic */ kzc(ozc ozcVar, byte b) {
        this.a = b;
        this.b = ozcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ozc ozcVar = this.b;
        switch (b) {
            case 0:
                li2 li2Var = ozcVar.a;
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                ozcVar.v();
                break;
        }
    }
}
