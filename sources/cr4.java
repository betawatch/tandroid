// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr4 implements qmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ tx1 b;
    public final /* synthetic */ dr5 c;

    public /* synthetic */ cr4(tx1 tx1Var, dr5 dr5Var) {
        this.b = tx1Var;
        this.c = dr5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // qmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        dr5 dr5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = dr5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof nm3) && !(eVar instanceof wp6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof wp6) ? ((wp6) eVar2).N : eVar2;
                    z = eVar3 instanceof nm3;
                    tx1 tx1Var = this.b;
                    if (z) {
                        tx1Var.a(eVar2);
                        break;
                    } else {
                        nm3 nm3Var = (nm3) eVar3;
                        nm3Var.g3();
                        bm.g3(new kp1(nm3Var, num, tx1Var, eVar2, (byte) 21), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof wp6)) {
                }
                z = eVar3 instanceof nm3;
                tx1 tx1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(dr5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ cr4(dr5 dr5Var, tx1 tx1Var) {
        this.c = dr5Var;
        this.b = tx1Var;
    }
}
