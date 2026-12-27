// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ua2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ib2 b;
    public final /* synthetic */ jn0 c;

    public /* synthetic */ ua2(ib2 ib2Var, jn0 jn0Var, byte b) {
        this.a = b;
        this.b = ib2Var;
        this.c = jn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jn0 jn0Var = this.c;
        ib2 ib2Var = this.b;
        switch (b) {
            case 0:
                uz9 uz9Var = ib2Var.N;
                View L1 = uz9Var.L1(jn0Var);
                if (!(L1 instanceof l0a)) {
                    uz9Var.j3.O(false);
                    break;
                } else {
                    ((l0a) L1).h(jn0Var, uz9Var.getMapDelegate());
                    break;
                }
            case 1:
                ib2Var.N.i5(jn0Var, 0);
                break;
            case 2:
                ib2Var.N.i5(jn0Var, 1);
                break;
            case 3:
                ib2Var.N.i5(jn0Var, 2);
                break;
            case 4:
                ib2Var.N.i5(jn0Var, 3);
                break;
            case 5:
                ib2Var.N.h5(jn0Var, new TL_iv.pageBlockParagraph());
                break;
            case 6:
                uz9 uz9Var2 = ib2Var.N;
                ArrayList arrayList = uz9.D4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                uz9Var2.g5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 7:
                uz9 uz9Var3 = ib2Var.N;
                ArrayList arrayList2 = uz9.D4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                uz9Var3.g5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 8:
                ib2Var.N.h5(jn0Var, new TL_iv.pageBlockPreformatted());
                break;
            default:
                ib2Var.N.h5(jn0Var, new TL_iv.pageBlockFooter());
                break;
        }
    }
}
