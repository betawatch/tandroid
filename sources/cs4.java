// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class cs4 implements ubf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ox1 b;
    public final /* synthetic */ lr5 c;

    public /* synthetic */ cs4(ox1 ox1Var, lr5 lr5Var) {
        this.b = ox1Var;
        this.c = lr5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // ubf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        lr5 lr5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = lr5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof an3) && !(eVar instanceof yq6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof yq6) ? ((yq6) eVar2).Q : eVar2;
                    z = eVar3 instanceof an3;
                    ox1 ox1Var = this.b;
                    if (z) {
                        ox1Var.a(eVar2);
                        break;
                    } else {
                        an3 an3Var = (an3) eVar3;
                        an3Var.n3();
                        nm.i3(new qp1(an3Var, num, ox1Var, eVar2, (byte) 19), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof yq6)) {
                }
                z = eVar3 instanceof an3;
                ox1 ox1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(lr5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ cs4(lr5 lr5Var, ox1 ox1Var) {
        this.c = lr5Var;
        this.b = ox1Var;
    }
}
