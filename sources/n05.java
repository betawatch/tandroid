// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n05 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i15 b;

    public /* synthetic */ n05(i15 i15Var, byte b) {
        this.a = b;
        this.b = i15Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        i15 i15Var = this.b;
        switch (b) {
            case 0:
                i15Var.q2.setTitleMinSideInset(pl.M(6.0f) + ((Integer) obj).intValue());
                break;
            default:
                List list = (List) obj;
                if (i15Var.getContext() != null && !i15Var.I) {
                    ArrayList c = mo0.c(1, list);
                    i15Var.Q1 = c;
                    List d = mo0.d(c);
                    i15Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        i15Var.W0();
                        lfc lfcVar = i15Var.P1;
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
