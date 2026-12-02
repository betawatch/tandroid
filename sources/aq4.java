// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq4 implements qic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ty1 b;
    public final /* synthetic */ ro5 c;

    public /* synthetic */ aq4(ty1 ty1Var, ro5 ro5Var) {
        this.b = ty1Var;
        this.c = ro5Var;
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
        ro5 ro5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = ro5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof rl3) && !(eVar instanceof fn6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof fn6) ? ((fn6) eVar2).N : eVar2;
                    z = eVar3 instanceof rl3;
                    ty1 ty1Var = this.b;
                    if (z) {
                        ty1Var.a(eVar2);
                        break;
                    } else {
                        rl3 rl3Var = (rl3) eVar3;
                        rl3Var.g3();
                        ol.e3(new cp1(rl3Var, num, ty1Var, eVar2, (byte) 21), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof fn6)) {
                }
                z = eVar3 instanceof rl3;
                ty1 ty1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(ro5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ aq4(ro5 ro5Var, ty1 ty1Var) {
        this.c = ro5Var;
        this.b = ty1Var;
    }
}
