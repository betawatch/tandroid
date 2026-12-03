// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l05 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g15 b;

    public /* synthetic */ l05(g15 g15Var, byte b) {
        this.a = b;
        this.b = g15Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        g15 g15Var = this.b;
        switch (b) {
            case 0:
                g15Var.q2.setTitleMinSideInset(ol.M(6.0f) + ((Integer) obj).intValue());
                break;
            default:
                List list = (List) obj;
                if (g15Var.getContext() != null && !g15Var.I) {
                    ArrayList c = lo0.c(1, list);
                    g15Var.Q1 = c;
                    List d = lo0.d(c);
                    g15Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        g15Var.W0();
                        kfc kfcVar = g15Var.P1;
                        if (kfcVar != null) {
                            kfcVar.O(true);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
