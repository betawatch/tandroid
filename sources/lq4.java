// default package

import java.util.List;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq4 implements mkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ yy1 b;
    public final /* synthetic */ fp5 c;

    public /* synthetic */ lq4(yy1 yy1Var, fp5 fp5Var) {
        this.b = yy1Var;
        this.c = fp5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // mkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        boolean z;
        byte b = this.a;
        fp5 fp5Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                List fragmentStack = fp5Var.getFragmentStack();
                boolean z2 = true;
                e eVar = null;
                for (int size = fragmentStack.size() - 1; size >= 0; size--) {
                    eVar = (e) fragmentStack.get(size);
                    if (!(eVar instanceof xl3) && !(eVar instanceof wn6)) {
                        if (z2) {
                            eVar.finishFragment();
                            z2 = false;
                        } else {
                            eVar.removeSelfFromStack();
                        }
                    }
                    e eVar2 = eVar;
                    e eVar3 = !(eVar2 instanceof wn6) ? ((wn6) eVar2).N : eVar2;
                    z = eVar3 instanceof xl3;
                    yy1 yy1Var = this.b;
                    if (z) {
                        yy1Var.a(eVar2);
                        break;
                    } else {
                        xl3 xl3Var = (xl3) eVar3;
                        xl3Var.f3();
                        ul.f3(new jp1(xl3Var, num, yy1Var, eVar2, (byte) 21), 80L);
                        break;
                    }
                }
                e eVar22 = eVar;
                if (!(eVar22 instanceof wn6)) {
                }
                z = eVar3 instanceof xl3;
                yy1 yy1Var2 = this.b;
                if (z) {
                }
                break;
            default:
                this.b.a(fp5Var.getLastFragment());
                break;
        }
    }

    public /* synthetic */ lq4(fp5 fp5Var, yy1 yy1Var) {
        this.c = fp5Var;
        this.b = yy1Var;
    }
}
