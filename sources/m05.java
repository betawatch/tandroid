// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m05 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h15 b;

    public /* synthetic */ m05(h15 h15Var, byte b) {
        this.a = b;
        this.b = h15Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        h15 h15Var = this.b;
        switch (b) {
            case 0:
                h15Var.q2.setTitleMinSideInset(ol.M(6.0f) + ((Integer) obj).intValue());
                break;
            default:
                List list = (List) obj;
                if (h15Var.getContext() != null && !h15Var.I) {
                    ArrayList c = lo0.c(1, list);
                    h15Var.Q1 = c;
                    List d = lo0.d(c);
                    h15Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        h15Var.W0();
                        lfc lfcVar = h15Var.P1;
                        if (lfcVar != null) {
                            lfcVar.O(true);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
