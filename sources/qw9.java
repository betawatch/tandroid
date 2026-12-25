// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class qw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kx9 b;
    public final /* synthetic */ mn0 c;

    public /* synthetic */ qw9(kx9 kx9Var, mn0 mn0Var, byte b) {
        this.a = b;
        this.b = kx9Var;
        this.c = mn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mn0 mn0Var = this.c;
        kx9 kx9Var = this.b;
        switch (b) {
            case 0:
                View L1 = kx9Var.T.L1(mn0Var);
                boolean z = L1 instanceof rz9;
                az9 az9Var = kx9Var.T;
                if (!z) {
                    az9Var.j3.O(false);
                    break;
                } else {
                    ((rz9) L1).h(mn0Var, az9Var.getMapDelegate());
                    break;
                }
            case 1:
                az9 az9Var2 = kx9Var.T;
                ArrayList arrayList = az9.D4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                az9Var2.g5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 2:
                kx9Var.T.h5(mn0Var, new TL_iv.pageBlockPreformatted());
                break;
            case 3:
                kx9Var.T.h5(mn0Var, new TL_iv.pageBlockFooter());
                break;
            case 4:
                kx9Var.T.h5(mn0Var, new TL_iv.pageBlockParagraph());
                break;
            case 5:
                az9 az9Var3 = kx9Var.T;
                ArrayList arrayList2 = az9.D4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                az9Var3.g5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 6:
                kx9Var.T.i5(mn0Var, 0);
                break;
            case 7:
                kx9Var.T.i5(mn0Var, 1);
                break;
            case 8:
                kx9Var.T.i5(mn0Var, 2);
                break;
            default:
                kx9Var.T.i5(mn0Var, 3);
                break;
        }
    }
}
