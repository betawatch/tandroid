// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp4 implements vhc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ gy1 b;
    public final /* synthetic */ wn5 c;

    public /* synthetic */ gp4(gy1 gy1Var, wn5 wn5Var) {
        this.b = gy1Var;
        this.c = wn5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // vhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        wn5 wn5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = wn5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof yk3) && !(eVar instanceof lm6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof lm6) ? ((lm6) eVar2).N : eVar2;
                    z = eVar3 instanceof yk3;
                    gy1 gy1Var = this.b;
                    if (z) {
                        gy1Var.a(eVar2);
                        break;
                    } else {
                        yk3 yk3Var = (yk3) eVar3;
                        yk3Var.g3();
                        gl.e3(new po1(yk3Var, num, gy1Var, eVar2, (byte) 21), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof lm6)) {
                }
                z = eVar3 instanceof yk3;
                gy1 gy1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(wn5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ gp4(wn5 wn5Var, gy1 gy1Var) {
        this.c = wn5Var;
        this.b = gy1Var;
    }
}
