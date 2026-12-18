// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bv4 implements yvc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ py1 b;
    public final /* synthetic */ aw5 c;

    public /* synthetic */ bv4(py1 py1Var, aw5 aw5Var) {
        this.b = py1Var;
        this.c = aw5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // yvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        aw5 aw5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = aw5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof bp3) && !(eVar instanceof iv6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof iv6) ? ((iv6) eVar2).Q : eVar2;
                    z = eVar3 instanceof bp3;
                    py1 py1Var = this.b;
                    if (z) {
                        py1Var.a(eVar2);
                        break;
                    } else {
                        bp3 bp3Var = (bp3) eVar3;
                        bp3Var.n3();
                        cm.g3(new eq1((Object) bp3Var, (Object) num, (Object) py1Var, (Object) eVar2, (byte) 21), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof iv6)) {
                }
                z = eVar3 instanceof bp3;
                py1 py1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(aw5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ bv4(aw5 aw5Var, py1 py1Var) {
        this.c = aw5Var;
        this.b = py1Var;
    }
}
