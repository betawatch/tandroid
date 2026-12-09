// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f25 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a35 b;

    public /* synthetic */ f25(a35 a35Var, byte b) {
        this.a = b;
        this.b = a35Var;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        a35 a35Var = this.b;
        switch (b) {
            case 0:
                a35Var.q2.setTitleMinSideInset(bm.M(6.0f) + ((Integer) obj).intValue());
                break;
            default:
                List list = (List) obj;
                if (a35Var.getContext() != null && !a35Var.I) {
                    ArrayList c = wo0.c(1, list);
                    a35Var.Q1 = c;
                    List d = wo0.d(c);
                    a35Var.Q1 = d;
                    if (!((ArrayList) d).isEmpty()) {
                        a35Var.W0();
                        bic bicVar = a35Var.P1;
                        if (bicVar != null) {
                            bicVar.O(true);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
