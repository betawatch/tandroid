// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ea2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta2 b;
    public final /* synthetic */ mm0 c;

    public /* synthetic */ ea2(ta2 ta2Var, mm0 mm0Var, byte b) {
        this.a = b;
        this.b = ta2Var;
        this.c = mm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mm0 mm0Var = this.c;
        ta2 ta2Var = this.b;
        switch (b) {
            case 0:
                ky9 ky9Var = ta2Var.N;
                View J1 = ky9Var.J1(mm0Var);
                if (!(J1 instanceof bz9)) {
                    ky9Var.k3.O(false);
                    break;
                } else {
                    ((bz9) J1).g(mm0Var, ky9Var.getMapDelegate());
                    break;
                }
            case 1:
                ta2Var.N.g5(mm0Var, 0);
                break;
            case 2:
                ta2Var.N.g5(mm0Var, 1);
                break;
            case 3:
                ta2Var.N.g5(mm0Var, 2);
                break;
            case 4:
                ta2Var.N.g5(mm0Var, 3);
                break;
            case 5:
                ta2Var.N.f5(mm0Var, new TL_iv.pageBlockParagraph());
                break;
            case 6:
                ky9 ky9Var2 = ta2Var.N;
                ArrayList arrayList = ky9.E4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                ky9Var2.e5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 7:
                ky9 ky9Var3 = ta2Var.N;
                ArrayList arrayList2 = ky9.E4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                ky9Var3.e5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 8:
                ta2Var.N.f5(mm0Var, new TL_iv.pageBlockPreformatted());
                break;
            default:
                ta2Var.N.f5(mm0Var, new TL_iv.pageBlockFooter());
                break;
        }
    }
}
