// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp9 b;
    public final /* synthetic */ wl0 c;

    public /* synthetic */ cp9(wp9 wp9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = wp9Var;
        this.c = wl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        wp9 wp9Var = this.b;
        switch (b) {
            case 0:
                View J1 = wp9Var.Q.J1(wl0Var);
                boolean z = J1 instanceof ds9;
                mr9 mr9Var = wp9Var.Q;
                if (!z) {
                    mr9Var.h3.O(false);
                    break;
                } else {
                    ((ds9) J1).g(wl0Var, mr9Var.getMapDelegate());
                    break;
                }
            case 1:
                mr9 mr9Var2 = wp9Var.Q;
                ArrayList arrayList = mr9.B4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                mr9Var2.e5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 2:
                wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockPreformatted());
                break;
            case 3:
                wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockFooter());
                break;
            case 4:
                wp9Var.Q.f5(wl0Var, new TL_iv.pageBlockParagraph());
                break;
            case 5:
                mr9 mr9Var3 = wp9Var.Q;
                ArrayList arrayList2 = mr9.B4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                mr9Var3.e5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 6:
                wp9Var.Q.g5(wl0Var, 0);
                break;
            case 7:
                wp9Var.Q.g5(wl0Var, 1);
                break;
            case 8:
                wp9Var.Q.g5(wl0Var, 2);
                break;
            default:
                wp9Var.Q.g5(wl0Var, 3);
                break;
        }
    }
}
