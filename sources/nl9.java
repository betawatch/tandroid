// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gm9 b;
    public final /* synthetic */ jl0 c;

    public /* synthetic */ nl9(gm9 gm9Var, jl0 jl0Var, byte b) {
        this.a = b;
        this.b = gm9Var;
        this.c = jl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jl0 jl0Var = this.c;
        gm9 gm9Var = this.b;
        switch (b) {
            case 0:
                View J1 = gm9Var.Q.J1(jl0Var);
                boolean z = J1 instanceof oo9;
                xn9 xn9Var = gm9Var.Q;
                if (!z) {
                    xn9Var.g3.O(false);
                    break;
                } else {
                    ((oo9) J1).g(jl0Var, xn9Var.getMapDelegate());
                    break;
                }
            case 1:
                xn9 xn9Var2 = gm9Var.Q;
                ArrayList arrayList = xn9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                xn9Var2.e5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 2:
                gm9Var.Q.f5(jl0Var, new TL_iv.pageBlockPreformatted());
                break;
            case 3:
                gm9Var.Q.f5(jl0Var, new TL_iv.pageBlockFooter());
                break;
            case 4:
                gm9Var.Q.f5(jl0Var, new TL_iv.pageBlockParagraph());
                break;
            case 5:
                xn9 xn9Var3 = gm9Var.Q;
                ArrayList arrayList2 = xn9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                xn9Var3.e5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 6:
                gm9Var.Q.g5(jl0Var, 0);
                break;
            case 7:
                gm9Var.Q.g5(jl0Var, 1);
                break;
            case 8:
                gm9Var.Q.g5(jl0Var, 2);
                break;
            default:
                gm9Var.Q.g5(jl0Var, 3);
                break;
        }
    }
}
