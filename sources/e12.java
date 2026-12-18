// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e12 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ l12 c;

    public /* synthetic */ e12(l lVar, l12 l12Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = l12Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l12 l12Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(l12Var);
                if (lVar.a == l12Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(l12Var);
                break;
        }
    }
}
