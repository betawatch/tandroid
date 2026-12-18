// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f12 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ pr5 c;

    public /* synthetic */ f12(l lVar, pr5 pr5Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = pr5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pr5 pr5Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(pr5Var);
                if (lVar.b == pr5Var) {
                    lVar.b = null;
                    break;
                }
                break;
            case 1:
                lVar.removeView(pr5Var);
                if (lVar.b == pr5Var) {
                    lVar.b = null;
                    break;
                }
                break;
            default:
                lVar.removeView(pr5Var);
                break;
        }
    }
}
