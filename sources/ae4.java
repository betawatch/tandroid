// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ae4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ je4 b;
    public final /* synthetic */ ke4 c;

    public /* synthetic */ ae4(je4 je4Var, ke4 ke4Var, byte b) {
        this.a = b;
        this.b = je4Var;
        this.c = ke4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                je4 je4Var = this.b;
                ke4 ke4Var = this.c;
                ArrayList arrayList = je4Var.m;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    je4Var.m = arrayList;
                }
                if (ke4Var != null && !arrayList.contains(ke4Var)) {
                    je4Var.m.add(ke4Var);
                }
                if (!je4Var.m.isEmpty()) {
                    Utilities.d.a(je4Var.f1);
                }
                if (ke4Var != null && je4Var.Y != 1 && je4Var.Y != 0) {
                    ke4Var.a();
                    break;
                }
                break;
            default:
                je4 je4Var2 = this.b;
                ke4 ke4Var2 = this.c;
                if (je4Var2.m != null) {
                    ef4.d("FileLoadOperation " + je4Var2.r + " removing stream listener " + ke4Var2);
                    je4Var2.m.remove(ke4Var2);
                    break;
                }
                break;
        }
    }
}
