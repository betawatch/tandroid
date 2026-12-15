// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class er4 implements xmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ux1 b;
    public final /* synthetic */ fr5 c;

    public /* synthetic */ er4(ux1 ux1Var, fr5 fr5Var) {
        this.b = ux1Var;
        this.c = fr5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // xmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        fr5 fr5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = fr5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof om3) && !(eVar instanceof yp6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof yp6) ? ((yp6) eVar2).N : eVar2;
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
                if (!(eVar22 instanceof yp6)) {
                }
                z = eVar3 instanceof om3;
                ux1 ux1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(fr5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ er4(fr5 fr5Var, ux1 ux1Var) {
        this.c = fr5Var;
        this.b = ux1Var;
    }
}
