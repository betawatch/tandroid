// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b82 b;
    public final /* synthetic */ mk0 c;

    public /* synthetic */ m72(b82 b82Var, mk0 mk0Var, byte b) {
        this.a = b;
        this.b = b82Var;
        this.c = mk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mk0 mk0Var = this.c;
        b82 b82Var = this.b;
        switch (b) {
            case 0:
                xk9 xk9Var = b82Var.r;
                View F1 = xk9Var.F1(mk0Var);
                if (!(F1 instanceof ol9)) {
                    xk9Var.g3.O(false);
                    break;
                } else {
                    ((ol9) F1).g(mk0Var, xk9Var.getMapDelegate());
                    break;
                }
            case 1:
                b82Var.r.c5(mk0Var, 0);
                break;
            case 2:
                b82Var.r.c5(mk0Var, 1);
                break;
            case 3:
                b82Var.r.c5(mk0Var, 2);
                break;
            case 4:
                b82Var.r.c5(mk0Var, 3);
                break;
            case 5:
                b82Var.r.b5(mk0Var, new TL_iv.pageBlockParagraph());
                break;
            case 6:
                xk9 xk9Var2 = b82Var.r;
                ArrayList arrayList = xk9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                xk9Var2.a5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 7:
                xk9 xk9Var3 = b82Var.r;
                ArrayList arrayList2 = xk9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                xk9Var3.a5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 8:
                b82Var.r.b5(mk0Var, new TL_iv.pageBlockPreformatted());
                break;
            default:
                b82Var.r.b5(mk0Var, new TL_iv.pageBlockFooter());
                break;
        }
    }
}
