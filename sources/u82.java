// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h92 b;
    public final /* synthetic */ nm0 c;

    public /* synthetic */ u82(h92 h92Var, nm0 nm0Var, byte b) {
        this.a = b;
        this.b = h92Var;
        this.c = nm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nm0 nm0Var = this.c;
        h92 h92Var = this.b;
        switch (b) {
            case 0:
                mq9 mq9Var = h92Var.N;
                View L1 = mq9Var.L1(nm0Var);
                if (!(L1 instanceof dr9)) {
                    mq9Var.j3.O(false);
                    break;
                } else {
                    ((dr9) L1).g(nm0Var, mq9Var.getMapDelegate());
                    break;
                }
            case 1:
                h92Var.N.i5(nm0Var, 0);
                break;
            case 2:
                h92Var.N.i5(nm0Var, 1);
                break;
            case 3:
                h92Var.N.i5(nm0Var, 2);
                break;
            case 4:
                h92Var.N.i5(nm0Var, 3);
                break;
            case 5:
                h92Var.N.h5(nm0Var, new TL_iv.pageBlockParagraph());
                break;
            case 6:
                mq9 mq9Var2 = h92Var.N;
                ArrayList arrayList = mq9.D4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                mq9Var2.g5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 7:
                mq9 mq9Var3 = h92Var.N;
                ArrayList arrayList2 = mq9.D4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                mq9Var3.g5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 8:
                h92Var.N.h5(nm0Var, new TL_iv.pageBlockPreformatted());
                break;
            default:
                h92Var.N.h5(nm0Var, new TL_iv.pageBlockFooter());
                break;
        }
    }
}
