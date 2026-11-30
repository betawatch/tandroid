// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nrc implements at3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ trc b;

    public /* synthetic */ nrc(trc trcVar, byte b) {
        this.a = b;
        this.b = trcVar;
    }

    @Override // at3
    public final void a(hsa hsaVar, float f, float f2) {
        byte b = this.a;
        trc trcVar = this.b;
        switch (b) {
            case 0:
                trcVar.C = f;
                trcVar.a.invalidate();
                break;
            case 1:
                trcVar.c0 = f;
                fl1 fl1Var = trcVar.a;
                fl1Var.invalidate();
                if (fl1Var.getParent() instanceof View) {
                    ((View) fl1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                trcVar.a0 = f;
                fl1 fl1Var2 = trcVar.a;
                fl1Var2.invalidate();
                if (fl1Var2.getParent() instanceof View) {
                    ((View) fl1Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
