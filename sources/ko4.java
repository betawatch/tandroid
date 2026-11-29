// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko4 implements rfc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ox1 b;
    public final /* synthetic */ qm5 c;

    public /* synthetic */ ko4(ox1 ox1Var, qm5 qm5Var) {
        this.b = ox1Var;
        this.c = qm5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // rfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        qm5 qm5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = qm5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof bl3) && !(eVar instanceof fl6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof fl6) ? ((fl6) eVar2).M : eVar2;
                    z = eVar3 instanceof bl3;
                    ox1 ox1Var = this.b;
                    if (z) {
                        ox1Var.a(eVar2);
                        break;
                    } else {
                        bl3 bl3Var = (bl3) eVar3;
                        bl3Var.g3();
                        hm.d3(new bp1(bl3Var, num, ox1Var, eVar2, (byte) 21), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof fl6)) {
                }
                z = eVar3 instanceof bl3;
                ox1 ox1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(qm5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ ko4(qm5 qm5Var, ox1 ox1Var) {
        this.c = qm5Var;
        this.b = ox1Var;
    }
}
