// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class un4 implements xjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ aw1 b;
    public final /* synthetic */ hm5 c;

    public /* synthetic */ un4(aw1 aw1Var, hm5 hm5Var) {
        this.b = aw1Var;
        this.c = hm5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // xjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        hm5 hm5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = hm5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof dk3) && !(eVar instanceof dl6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof dl6) ? ((dl6) eVar2).Q : eVar2;
                    z = eVar3 instanceof dk3;
                    aw1 aw1Var = this.b;
                    if (z) {
                        aw1Var.a(eVar2);
                        break;
                    } else {
                        dk3 dk3Var = (dk3) eVar3;
                        dk3Var.n3();
                        pm.i3(new po1(dk3Var, num, aw1Var, eVar2, (byte) 19), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof dl6)) {
                }
                z = eVar3 instanceof dk3;
                aw1 aw1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(hm5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ un4(hm5 hm5Var, aw1 aw1Var) {
        this.c = hm5Var;
        this.b = aw1Var;
    }
}
