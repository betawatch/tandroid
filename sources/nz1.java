// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nz1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ rz1 c;

    public /* synthetic */ nz1(l lVar, rz1 rz1Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = rz1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rz1 rz1Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(rz1Var);
                break;
            case 1:
                lVar.removeView(rz1Var);
                break;
            case 2:
                lVar.removeView(rz1Var);
                if (lVar.a == rz1Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(rz1Var);
                if (lVar.b == rz1Var) {
                    lVar.b = null;
                    break;
                }
                break;
        }
    }
}
