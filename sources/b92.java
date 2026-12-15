// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q92 b;
    public final /* synthetic */ wl0 c;

    public /* synthetic */ b92(q92 q92Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = q92Var;
        this.c = wl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        q92 q92Var = this.b;
        switch (b) {
            case 0:
                mr9 mr9Var = q92Var.K;
                View J1 = mr9Var.J1(wl0Var);
                if (!(J1 instanceof ds9)) {
                    mr9Var.h3.O(false);
                    break;
                } else {
                    ((ds9) J1).g(wl0Var, mr9Var.getMapDelegate());
                    break;
                }
            case 1:
                q92Var.K.g5(wl0Var, 0);
                break;
            case 2:
                q92Var.K.g5(wl0Var, 1);
                break;
            case 3:
                q92Var.K.g5(wl0Var, 2);
                break;
            case 4:
                q92Var.K.g5(wl0Var, 3);
                break;
            case 5:
                q92Var.K.f5(wl0Var, new TL_iv.pageBlockParagraph());
                break;
            case 6:
                mr9 mr9Var2 = q92Var.K;
                ArrayList arrayList = mr9.B4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                mr9Var2.e5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 7:
                mr9 mr9Var3 = q92Var.K;
                ArrayList arrayList2 = mr9.B4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                mr9Var3.e5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 8:
                q92Var.K.f5(wl0Var, new TL_iv.pageBlockPreformatted());
                break;
            default:
                q92Var.K.f5(wl0Var, new TL_iv.pageBlockFooter());
                break;
        }
    }
}
