// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq4 implements qic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ uy1 b;
    public final /* synthetic */ so5 c;

    public /* synthetic */ bq4(uy1 uy1Var, so5 so5Var) {
        this.b = uy1Var;
        this.c = so5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // qic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        so5 so5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = so5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof sl3) && !(eVar instanceof gn6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof gn6) ? ((gn6) eVar2).N : eVar2;
                    z = eVar3 instanceof sl3;
                    uy1 uy1Var = this.b;
                    if (z) {
                        uy1Var.a(eVar2);
                        break;
                    } else {
                        sl3 sl3Var = (sl3) eVar3;
                        sl3Var.g3();
                        pl.f3(new ep1(sl3Var, num, uy1Var, eVar2, (byte) 21), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof gn6)) {
                }
                z = eVar3 instanceof sl3;
                uy1 uy1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(so5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ bq4(so5 so5Var, uy1 uy1Var) {
        this.c = so5Var;
        this.b = uy1Var;
    }
}
