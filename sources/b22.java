// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class b22 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ ss5 c;

    public /* synthetic */ b22(l lVar, ss5 ss5Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = ss5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ss5 ss5Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(ss5Var);
                if (lVar.b == ss5Var) {
                    lVar.b = null;
                    break;
                }
                break;
            case 1:
                lVar.removeView(ss5Var);
                if (lVar.b == ss5Var) {
                    lVar.b = null;
                    break;
                }
                break;
            default:
                lVar.removeView(ss5Var);
                break;
        }
    }
}
