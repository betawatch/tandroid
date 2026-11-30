// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nk9 b;
    public final /* synthetic */ mk0 c;

    public /* synthetic */ uj9(nk9 nk9Var, mk0 mk0Var, byte b) {
        this.a = b;
        this.b = nk9Var;
        this.c = mk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mk0 mk0Var = this.c;
        nk9 nk9Var = this.b;
        switch (b) {
            case 0:
                View F1 = nk9Var.Q.F1(mk0Var);
                boolean z = F1 instanceof vm9;
                em9 em9Var = nk9Var.Q;
                if (!z) {
                    em9Var.g3.O(false);
                    break;
                } else {
                    ((vm9) F1).g(mk0Var, em9Var.getMapDelegate());
                    break;
                }
            case 1:
                em9 em9Var2 = nk9Var.Q;
                ArrayList arrayList = em9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                em9Var2.a5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 2:
                nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockPreformatted());
                break;
            case 3:
                nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockFooter());
                break;
            case 4:
                nk9Var.Q.b5(mk0Var, new TL_iv.pageBlockParagraph());
                break;
            case 5:
                em9 em9Var3 = nk9Var.Q;
                ArrayList arrayList2 = em9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                em9Var3.a5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 6:
                nk9Var.Q.c5(mk0Var, 0);
                break;
            case 7:
                nk9Var.Q.c5(mk0Var, 1);
                break;
            case 8:
                nk9Var.Q.c5(mk0Var, 2);
                break;
            default:
                nk9Var.Q.c5(mk0Var, 3);
                break;
        }
    }
}
