// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fw4 implements kyc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ww1 b;
    public final /* synthetic */ hx5 c;

    public /* synthetic */ fw4(ww1 ww1Var, hx5 hx5Var) {
        this.b = ww1Var;
        this.c = hx5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // kyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        hx5 hx5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = hx5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof gq3) && !(eVar instanceof sw6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof sw6) ? ((sw6) eVar2).Q : eVar2;
                    z = eVar3 instanceof gq3;
                    ww1 ww1Var = this.b;
                    if (z) {
                        ww1Var.a(eVar2);
                        break;
                    } else {
                        gq3 gq3Var = (gq3) eVar3;
                        gq3Var.n3();
                        cn.h3(new dr1(gq3Var, num, ww1Var, eVar2, (byte) 19), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof sw6)) {
                }
                z = eVar3 instanceof gq3;
                ww1 ww1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(hx5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ fw4(hx5 hx5Var, ww1 ww1Var) {
        this.c = hx5Var;
        this.b = ww1Var;
    }
}
