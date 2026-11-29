// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class j82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y82 b;
    public final /* synthetic */ ml0 c;

    public /* synthetic */ j82(y82 y82Var, ml0 ml0Var, byte b) {
        this.a = b;
        this.b = y82Var;
        this.c = ml0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ml0 ml0Var = this.c;
        y82 y82Var = this.b;
        switch (b) {
            case 0:
                hl9 hl9Var = y82Var.r;
                View E1 = hl9Var.E1(ml0Var);
                if (!(E1 instanceof yl9)) {
                    hl9Var.g3.O(false);
                    break;
                } else {
                    ((yl9) E1).g(ml0Var, hl9Var.getMapDelegate());
                    break;
                }
            case 1:
                y82Var.r.b5(ml0Var, 0);
                break;
            case 2:
                y82Var.r.b5(ml0Var, 1);
                break;
            case 3:
                y82Var.r.b5(ml0Var, 2);
                break;
            case 4:
                y82Var.r.b5(ml0Var, 3);
                break;
            case 5:
                y82Var.r.a5(ml0Var, new TL_iv.pageBlockParagraph());
                break;
            case 6:
                hl9 hl9Var2 = y82Var.r;
                ArrayList arrayList = hl9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                hl9Var2.Z4(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 7:
                hl9 hl9Var3 = y82Var.r;
                ArrayList arrayList2 = hl9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                hl9Var3.Z4(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 8:
                y82Var.r.a5(ml0Var, new TL_iv.pageBlockPreformatted());
                break;
            default:
                y82Var.r.a5(ml0Var, new TL_iv.pageBlockFooter());
                break;
        }
    }
}
