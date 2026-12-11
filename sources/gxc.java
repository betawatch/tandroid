// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class gxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxc b;

    public /* synthetic */ gxc(kxc kxcVar, byte b) {
        this.a = b;
        this.b = kxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kxc kxcVar = this.b;
        switch (b) {
            case 0:
                mm1 mm1Var = kxcVar.a;
                if (mm1Var.getParent() instanceof View) {
                    ((View) mm1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                kxcVar.p();
                break;
        }
    }
}
