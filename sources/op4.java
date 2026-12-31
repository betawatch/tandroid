// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class op4 implements yjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ mw1 b;
    public final /* synthetic */ fo5 c;

    public /* synthetic */ op4(mw1 mw1Var, fo5 fo5Var) {
        this.b = mw1Var;
        this.c = fo5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // yjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        fo5 fo5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = fo5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof jl3) && !(eVar instanceof hn6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof hn6) ? ((hn6) eVar2).Q : eVar2;
                    z = eVar3 instanceof jl3;
                    mw1 mw1Var = this.b;
                    if (z) {
                        mw1Var.a(eVar2);
                        break;
                    } else {
                        jl3 jl3Var = (jl3) eVar3;
                        jl3Var.n3();
                        pm.i3(new wo1(jl3Var, num, mw1Var, eVar2, (byte) 19), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof hn6)) {
                }
                z = eVar3 instanceof jl3;
                mw1 mw1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(fo5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ op4(fo5 fo5Var, mw1 mw1Var) {
        this.c = fo5Var;
        this.b = mw1Var;
    }
}
