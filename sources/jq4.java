// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jq4 implements fkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ty1 b;
    public final /* synthetic */ zo5 c;

    public /* synthetic */ jq4(ty1 ty1Var, zo5 zo5Var) {
        this.b = ty1Var;
        this.c = zo5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        zo5 zo5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = zo5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof rl3) && !(eVar instanceof qn6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof qn6) ? ((qn6) eVar2).N : eVar2;
                    z = eVar3 instanceof rl3;
                    ty1 ty1Var = this.b;
                    if (z) {
                        ty1Var.a(eVar2);
                        break;
                    } else {
                        rl3 rl3Var = (rl3) eVar3;
                        rl3Var.g3();
                        pl.f3(new dp1(rl3Var, num, ty1Var, eVar2, (byte) 21), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof qn6)) {
                }
                z = eVar3 instanceof rl3;
                ty1 ty1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(zo5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ jq4(zo5 zo5Var, ty1 ty1Var) {
        this.c = zo5Var;
        this.b = ty1Var;
    }
}
