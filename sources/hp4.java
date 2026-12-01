// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp4 implements shc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ gy1 b;
    public final /* synthetic */ xn5 c;

    public /* synthetic */ hp4(gy1 gy1Var, xn5 xn5Var) {
        this.b = gy1Var;
        this.c = xn5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // shc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        xn5 xn5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = xn5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof yk3) && !(eVar instanceof mm6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof mm6) ? ((mm6) eVar2).N : eVar2;
                    z = eVar3 instanceof yk3;
                    gy1 gy1Var = this.b;
                    if (z) {
                        gy1Var.a(eVar2);
                        break;
                    } else {
                        yk3 yk3Var = (yk3) eVar3;
                        yk3Var.f3();
                        gl.e3(new po1(yk3Var, num, gy1Var, eVar2, (byte) 21), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof mm6)) {
                }
                z = eVar3 instanceof yk3;
                gy1 gy1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(xn5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ hp4(xn5 xn5Var, gy1 gy1Var) {
        this.c = xn5Var;
        this.b = gy1Var;
    }
}
