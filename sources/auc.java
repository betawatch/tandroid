// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class auc implements zt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ guc b;

    public /* synthetic */ auc(guc gucVar, byte b) {
        this.a = b;
        this.b = gucVar;
    }

    @Override // zt3
    public final void a(tua tuaVar, float f, float f2) {
        byte b = this.a;
        guc gucVar = this.b;
        switch (b) {
            case 0:
                gucVar.C = f;
                gucVar.a.invalidate();
                break;
            case 1:
                gucVar.c0 = f;
                rl1 rl1Var = gucVar.a;
                rl1Var.invalidate();
                if (rl1Var.getParent() instanceof View) {
                    ((View) rl1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                gucVar.a0 = f;
                rl1 rl1Var2 = gucVar.a;
                rl1Var2.invalidate();
                if (rl1Var2.getParent() instanceof View) {
                    ((View) rl1Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
