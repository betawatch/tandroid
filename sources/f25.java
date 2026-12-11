// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f25 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a35 b;

    public /* synthetic */ f25(a35 a35Var, byte b) {
        this.a = b;
        this.b = a35Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        a35 a35Var = this.b;
        switch (b) {
            case 0:
                a35Var.r2.setTitleMinSideInset(am.M(6.0f) + ((Integer) obj).intValue());
                break;
            default:
                List list = (List) obj;
                if (a35Var.getContext() != null && !a35Var.I) {
                    ArrayList c = xo0.c(1, list);
                    a35Var.Q1 = c;
                    List d = xo0.d(c);
                    a35Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        a35Var.W0();
                        rhc rhcVar = a35Var.P1;
                        if (rhcVar != null) {
                            rhcVar.O(true);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
