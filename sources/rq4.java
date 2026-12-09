// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rq4 implements glc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ xx1 b;
    public final /* synthetic */ jq5 c;

    public /* synthetic */ rq4(xx1 xx1Var, jq5 jq5Var) {
        this.b = xx1Var;
        this.c = jq5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // glc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        jq5 jq5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = jq5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof bm3) && !(eVar instanceof cp6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof cp6) ? ((cp6) eVar2).N : eVar2;
                    z = eVar3 instanceof bm3;
                    xx1 xx1Var = this.b;
                    if (z) {
                        xx1Var.a(eVar2);
                        break;
                    } else {
                        bm3 bm3Var = (bm3) eVar3;
                        bm3Var.f3();
                        bm.g3(new np1(bm3Var, num, xx1Var, eVar2, (byte) 21), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof cp6)) {
                }
                z = eVar3 instanceof bm3;
                xx1 xx1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(jq5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ rq4(jq5 jq5Var, xx1 xx1Var) {
        this.c = jq5Var;
        this.b = xx1Var;
    }
}
