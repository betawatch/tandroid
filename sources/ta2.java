// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ta2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hb2 b;
    public final /* synthetic */ jn0 c;

    public /* synthetic */ ta2(hb2 hb2Var, jn0 jn0Var, byte b) {
        this.a = b;
        this.b = hb2Var;
        this.c = jn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jn0 jn0Var = this.c;
        hb2 hb2Var = this.b;
        switch (b) {
            case 0:
                uy9 uy9Var = hb2Var.N;
                View L1 = uy9Var.L1(jn0Var);
                if (!(L1 instanceof lz9)) {
                    uy9Var.j3.O(false);
                    break;
                } else {
                    ((lz9) L1).h(jn0Var, uy9Var.getMapDelegate());
                    break;
                }
            case 1:
                hb2Var.N.i5(jn0Var, 0);
                break;
            case 2:
                hb2Var.N.i5(jn0Var, 1);
                break;
            case 3:
                hb2Var.N.i5(jn0Var, 2);
                break;
            case 4:
                hb2Var.N.i5(jn0Var, 3);
                break;
            case 5:
                hb2Var.N.h5(jn0Var, new TL_iv.pageBlockParagraph());
                break;
            case 6:
                uy9 uy9Var2 = hb2Var.N;
                ArrayList arrayList = uy9.D4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                uy9Var2.g5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 7:
                uy9 uy9Var3 = hb2Var.N;
                ArrayList arrayList2 = uy9.D4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                uy9Var3.g5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 8:
                hb2Var.N.h5(jn0Var, new TL_iv.pageBlockPreformatted());
                break;
            default:
                hb2Var.N.h5(jn0Var, new TL_iv.pageBlockFooter());
                break;
        }
    }
}
