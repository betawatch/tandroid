// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class a22 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ g22 c;

    public /* synthetic */ a22(l lVar, g22 g22Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = g22Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g22 g22Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(g22Var);
                if (lVar.a == g22Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(g22Var);
                break;
        }
    }
}
