// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fx9 b;
    public final /* synthetic */ jn0 c;

    public /* synthetic */ kw9(fx9 fx9Var, jn0 jn0Var, byte b) {
        this.a = b;
        this.b = fx9Var;
        this.c = jn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jn0 jn0Var = this.c;
        fx9 fx9Var = this.b;
        switch (b) {
            case 0:
                View L1 = fx9Var.T.L1(jn0Var);
                boolean z = L1 instanceof lz9;
                uy9 uy9Var = fx9Var.T;
                if (!z) {
                    uy9Var.j3.O(false);
                    break;
                } else {
                    ((lz9) L1).h(jn0Var, uy9Var.getMapDelegate());
                    break;
                }
            case 1:
                uy9 uy9Var2 = fx9Var.T;
                ArrayList arrayList = uy9.D4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                uy9Var2.g5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 2:
                fx9Var.T.h5(jn0Var, new TL_iv.pageBlockPreformatted());
                break;
            case 3:
                fx9Var.T.h5(jn0Var, new TL_iv.pageBlockFooter());
                break;
            case 4:
                fx9Var.T.h5(jn0Var, new TL_iv.pageBlockParagraph());
                break;
            case 5:
                uy9 uy9Var3 = fx9Var.T;
                ArrayList arrayList2 = uy9.D4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                uy9Var3.g5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 6:
                fx9Var.T.i5(jn0Var, 0);
                break;
            case 7:
                fx9Var.T.i5(jn0Var, 1);
                break;
            case 8:
                fx9Var.T.i5(jn0Var, 2);
                break;
            default:
                fx9Var.T.i5(jn0Var, 3);
                break;
        }
    }
}
