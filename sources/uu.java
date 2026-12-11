// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uu extends h9f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ uu(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // h9f
    public final void a(boolean z) {
        byte b = this.a;
        o oVar = this.b;
        switch (b) {
            case 0:
                if (z) {
                    oVar.i0.h(false);
                    break;
                }
                break;
            default:
                vy0 vy0Var = oVar.J;
                if (vy0Var != null) {
                    vy0Var.C0 = z;
                    break;
                }
                break;
        }
    }

    @Override // h9f
    public final void b() {
        switch (this.a) {
            case 0:
                if (am.F3()) {
                    new m41(this.b.h0, null).i(jh6.M0(2131743766, null)).j();
                    break;
                }
                break;
        }
    }
}
