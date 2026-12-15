// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fr4 implements cnc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ux1 b;
    public final /* synthetic */ ir5 c;

    public /* synthetic */ fr4(ux1 ux1Var, ir5 ir5Var) {
        this.b = ux1Var;
        this.c = ir5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // cnc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        ir5 ir5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = ir5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof om3) && !(eVar instanceof bq6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof bq6) ? ((bq6) eVar2).N : eVar2;
                    z = eVar3 instanceof om3;
                    ux1 ux1Var = this.b;
                    if (z) {
                        ux1Var.a(eVar2);
                        break;
                    } else {
                        om3 om3Var = (om3) eVar3;
                        om3Var.g3();
                        bm.g3(new kp1(om3Var, num, ux1Var, eVar2, (byte) 21), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof bq6)) {
                }
                z = eVar3 instanceof om3;
                ux1 ux1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(ir5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ fr4(ir5 ir5Var, ux1 ux1Var) {
        this.c = ir5Var;
        this.b = ux1Var;
    }
}
