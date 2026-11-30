// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ni9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj9 b;
    public final /* synthetic */ mk0 c;

    public /* synthetic */ ni9(gj9 gj9Var, mk0 mk0Var, byte b) {
        this.a = b;
        this.b = gj9Var;
        this.c = mk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mk0 mk0Var = this.c;
        gj9 gj9Var = this.b;
        switch (b) {
            case 0:
                View F1 = gj9Var.Q.F1(mk0Var);
                boolean z = F1 instanceof ol9;
                xk9 xk9Var = gj9Var.Q;
                if (!z) {
                    xk9Var.g3.O(false);
                    break;
                } else {
                    ((ol9) F1).g(mk0Var, xk9Var.getMapDelegate());
                    break;
                }
            case 1:
                xk9 xk9Var2 = gj9Var.Q;
                ArrayList arrayList = xk9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                xk9Var2.a5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 2:
                gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockPreformatted());
                break;
            case 3:
                gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockFooter());
                break;
            case 4:
                gj9Var.Q.b5(mk0Var, new TL_iv.pageBlockParagraph());
                break;
            case 5:
                xk9 xk9Var3 = gj9Var.Q;
                ArrayList arrayList2 = xk9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                xk9Var3.a5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 6:
                gj9Var.Q.c5(mk0Var, 0);
                break;
            case 7:
                gj9Var.Q.c5(mk0Var, 1);
                break;
            case 8:
                gj9Var.Q.c5(mk0Var, 2);
                break;
            default:
                gj9Var.Q.c5(mk0Var, 3);
                break;
        }
    }
}
