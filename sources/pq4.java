// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pq4 implements xkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ tx1 b;
    public final /* synthetic */ iq5 c;

    public /* synthetic */ pq4(tx1 tx1Var, iq5 iq5Var) {
        this.b = tx1Var;
        this.c = iq5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // xkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        iq5 iq5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = iq5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof am3) && !(eVar instanceof bp6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof bp6) ? ((bp6) eVar2).N : eVar2;
                    z = eVar3 instanceof am3;
                    tx1 tx1Var = this.b;
                    if (z) {
                        tx1Var.a(eVar2);
                        break;
                    } else {
                        am3 am3Var = (am3) eVar3;
                        am3Var.g3();
                        am.g3(new lp1(am3Var, num, tx1Var, eVar2, (byte) 21), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof bp6)) {
                }
                z = eVar3 instanceof am3;
                tx1 tx1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(iq5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ pq4(iq5 iq5Var, tx1 tx1Var) {
        this.c = iq5Var;
        this.b = tx1Var;
    }
}
