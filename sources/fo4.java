// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo4 implements gfc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ux1 b;
    public final /* synthetic */ vl5 c;

    public /* synthetic */ fo4(ux1 ux1Var, vl5 vl5Var) {
        this.b = ux1Var;
        this.c = vl5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // gfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        vl5 vl5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = vl5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof dk3) && !(eVar instanceof kk6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof kk6) ? ((kk6) eVar2).N : eVar2;
                    z = eVar3 instanceof dk3;
                    ux1 ux1Var = this.b;
                    if (z) {
                        ux1Var.a(eVar2);
                        break;
                    } else {
                        dk3 dk3Var = (dk3) eVar3;
                        dk3Var.f3();
                        gl.e3(new co1(dk3Var, num, ux1Var, eVar2, (byte) 21), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof kk6)) {
                }
                z = eVar3 instanceof dk3;
                ux1 ux1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(vl5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ fo4(vl5 vl5Var, ux1 ux1Var) {
        this.c = vl5Var;
        this.b = ux1Var;
    }
}
