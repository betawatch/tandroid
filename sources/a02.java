// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a02 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ g02 c;

    public /* synthetic */ a02(l lVar, g02 g02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = g02Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g02 g02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(g02Var);
                if (lVar.a == g02Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(g02Var);
                break;
        }
    }
}
