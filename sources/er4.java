// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class er4 implements cqc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ nx1 b;
    public final /* synthetic */ tr5 c;

    public /* synthetic */ er4(nx1 nx1Var, tr5 tr5Var) {
        this.b = nx1Var;
        this.c = tr5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // cqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        tr5 tr5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = tr5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof om3) && !(eVar instanceof qq6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof qq6) ? ((qq6) eVar2).N : eVar2;
                    z = eVar3 instanceof om3;
                    nx1 nx1Var = this.b;
                    if (z) {
                        nx1Var.a(eVar2);
                        break;
                    } else {
                        om3 om3Var = (om3) eVar3;
                        om3Var.g3();
                        bm.h3(new hp1(om3Var, num, nx1Var, eVar2, (byte) 19), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof qq6)) {
                }
                z = eVar3 instanceof om3;
                nx1 nx1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(tr5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ er4(tr5 tr5Var, nx1 nx1Var) {
        this.c = tr5Var;
        this.b = nx1Var;
    }
}
