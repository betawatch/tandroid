// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class dw4 implements cxc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ uw1 b;
    public final /* synthetic */ dx5 c;

    public /* synthetic */ dw4(uw1 uw1Var, dx5 dx5Var) {
        this.b = uw1Var;
        this.c = dx5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // cxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        dx5 dx5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = dx5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof eq3) && !(eVar instanceof pw6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof pw6) ? ((pw6) eVar2).Q : eVar2;
                    z = eVar3 instanceof eq3;
                    uw1 uw1Var = this.b;
                    if (z) {
                        uw1Var.a(eVar2);
                        break;
                    } else {
                        eq3 eq3Var = (eq3) eVar3;
                        eq3Var.n3();
                        cn.h3(new br1(eq3Var, num, uw1Var, eVar2, (byte) 19), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof pw6)) {
                }
                z = eVar3 instanceof eq3;
                uw1 uw1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(dx5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ dw4(dx5 dx5Var, uw1 uw1Var) {
        this.c = dx5Var;
        this.b = uw1Var;
    }
}
