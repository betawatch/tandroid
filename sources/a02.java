// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a02 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ e02 c;

    public /* synthetic */ a02(l lVar, e02 e02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = e02Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e02 e02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(e02Var);
                break;
            case 1:
                lVar.removeView(e02Var);
                break;
            case 2:
                lVar.removeView(e02Var);
                if (lVar.a == e02Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(e02Var);
                if (lVar.b == e02Var) {
                    lVar.b = null;
                    break;
                }
                break;
        }
    }
}
