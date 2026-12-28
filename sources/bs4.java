// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bs4 implements d8f {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ av1 b;
    public final /* synthetic */ jr5 c;

    public /* synthetic */ bs4(av1 av1Var, jr5 jr5Var) {
        this.b = av1Var;
        this.c = jr5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // d8f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        jr5 jr5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = jr5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof zm3) && !(eVar instanceof dq6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof dq6) ? ((dq6) eVar2).Q : eVar2;
                    z = eVar3 instanceof zm3;
                    av1 av1Var = this.b;
                    if (z) {
                        av1Var.a(eVar2);
                        break;
                    } else {
                        zm3 zm3Var = (zm3) eVar3;
                        zm3Var.n3();
                        nm.i3(new mp1(zm3Var, num, av1Var, eVar2, (byte) 19), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof dq6)) {
                }
                z = eVar3 instanceof zm3;
                av1 av1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(jr5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ bs4(jr5 jr5Var, av1 av1Var) {
        this.c = jr5Var;
        this.b = av1Var;
    }
}
