// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class exc implements av3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxc b;

    public /* synthetic */ exc(kxc kxcVar, byte b) {
        this.a = b;
        this.b = kxcVar;
    }

    @Override // av3
    public final void a(zxa zxaVar, float f, float f2) {
        byte b = this.a;
        kxc kxcVar = this.b;
        switch (b) {
            case 0:
                kxcVar.C = f;
                kxcVar.a.invalidate();
                break;
            case 1:
                kxcVar.c0 = f;
                mm1 mm1Var = kxcVar.a;
                mm1Var.invalidate();
                if (mm1Var.getParent() instanceof View) {
                    ((View) mm1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                kxcVar.a0 = f;
                mm1 mm1Var2 = kxcVar.a;
                mm1Var2.invalidate();
                if (mm1Var2.getParent() instanceof View) {
                    ((View) mm1Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
