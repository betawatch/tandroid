// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v05 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q15 b;

    public /* synthetic */ v05(q15 q15Var, byte b) {
        this.a = b;
        this.b = q15Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        q15 q15Var = this.b;
        switch (b) {
            case 0:
                q15Var.q2.setTitleMinSideInset(pl.M(6.0f) + ((Integer) obj).intValue());
                break;
            default:
                List list = (List) obj;
                if (q15Var.getContext() != null && !q15Var.I) {
                    ArrayList c = mo0.c(1, list);
                    q15Var.Q1 = c;
                    List d = mo0.d(c);
                    q15Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        q15Var.W0();
                        ahc ahcVar = q15Var.P1;
                        if (ahcVar != null) {
                            ahcVar.O(true);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
