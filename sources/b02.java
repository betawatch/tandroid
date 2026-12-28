// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b02 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ ym5 c;

    public /* synthetic */ b02(l lVar, ym5 ym5Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = ym5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ym5 ym5Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(ym5Var);
                if (lVar.b == ym5Var) {
                    lVar.b = null;
                    break;
                }
                break;
            case 1:
                lVar.removeView(ym5Var);
                if (lVar.b == ym5Var) {
                    lVar.b = null;
                    break;
                }
                break;
            default:
                lVar.removeView(ym5Var);
                break;
        }
    }
}
