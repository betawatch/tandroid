// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xo9 b;
    public final /* synthetic */ nm0 c;

    public /* synthetic */ eo9(xo9 xo9Var, nm0 nm0Var, byte b) {
        this.a = b;
        this.b = xo9Var;
        this.c = nm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nm0 nm0Var = this.c;
        xo9 xo9Var = this.b;
        switch (b) {
            case 0:
                View L1 = xo9Var.T.L1(nm0Var);
                boolean z = L1 instanceof dr9;
                mq9 mq9Var = xo9Var.T;
                if (!z) {
                    mq9Var.j3.O(false);
                    break;
                } else {
                    ((dr9) L1).g(nm0Var, mq9Var.getMapDelegate());
                    break;
                }
            case 1:
                mq9 mq9Var2 = xo9Var.T;
                ArrayList arrayList = mq9.D4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                mq9Var2.g5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 2:
                xo9Var.T.h5(nm0Var, new TL_iv.pageBlockPreformatted());
                break;
            case 3:
                xo9Var.T.h5(nm0Var, new TL_iv.pageBlockFooter());
                break;
            case 4:
                xo9Var.T.h5(nm0Var, new TL_iv.pageBlockParagraph());
                break;
            case 5:
                mq9 mq9Var3 = xo9Var.T;
                ArrayList arrayList2 = mq9.D4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                mq9Var3.g5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 6:
                xo9Var.T.i5(nm0Var, 0);
                break;
            case 7:
                xo9Var.T.i5(nm0Var, 1);
                break;
            case 8:
                xo9Var.T.i5(nm0Var, 2);
                break;
            default:
                xo9Var.T.i5(nm0Var, 3);
                break;
        }
    }
}
