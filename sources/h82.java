// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w82 b;
    public final /* synthetic */ xk0 c;

    public /* synthetic */ h82(w82 w82Var, xk0 xk0Var, byte b) {
        this.a = b;
        this.b = w82Var;
        this.c = xk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xk0 xk0Var = this.c;
        w82 w82Var = this.b;
        switch (b) {
            case 0:
                in9 in9Var = w82Var.K;
                View I1 = in9Var.I1(xk0Var);
                if (!(I1 instanceof zn9)) {
                    in9Var.g3.O(false);
                    break;
                } else {
                    ((zn9) I1).g(xk0Var, in9Var.getMapDelegate());
                    break;
                }
            case 1:
                w82Var.K.f5(xk0Var, 0);
                break;
            case 2:
                w82Var.K.f5(xk0Var, 1);
                break;
            case 3:
                w82Var.K.f5(xk0Var, 2);
                break;
            case 4:
                w82Var.K.f5(xk0Var, 3);
                break;
            case 5:
                w82Var.K.e5(xk0Var, new TL_iv.pageBlockParagraph());
                break;
            case 6:
                in9 in9Var2 = w82Var.K;
                ArrayList arrayList = in9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                in9Var2.d5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 7:
                in9 in9Var3 = w82Var.K;
                ArrayList arrayList2 = in9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                in9Var3.d5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 8:
                w82Var.K.e5(xk0Var, new TL_iv.pageBlockPreformatted());
                break;
            default:
                w82Var.K.e5(xk0Var, new TL_iv.pageBlockFooter());
                break;
        }
    }
}
