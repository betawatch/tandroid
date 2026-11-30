// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko4 implements ngc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ux1 b;
    public final /* synthetic */ zm5 c;

    public /* synthetic */ ko4(ux1 ux1Var, zm5 zm5Var) {
        this.b = ux1Var;
        this.c = zm5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // ngc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        zm5 zm5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = zm5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof gk3) && !(eVar instanceof ol6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof ol6) ? ((ol6) eVar2).N : eVar2;
                    z = eVar3 instanceof gk3;
                    ux1 ux1Var = this.b;
                    if (z) {
                        ux1Var.a(eVar2);
                        break;
                    } else {
                        gk3 gk3Var = (gk3) eVar3;
                        gk3Var.f3();
                        hl.e3(new co1(gk3Var, num, ux1Var, eVar2, (byte) 21), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof ol6)) {
                }
                z = eVar3 instanceof gk3;
                ux1 ux1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(zm5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ ko4(zm5 zm5Var, ux1 ux1Var) {
        this.c = zm5Var;
        this.b = ux1Var;
    }
}
