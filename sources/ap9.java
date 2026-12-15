// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ap9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ up9 b;
    public final /* synthetic */ wl0 c;

    public /* synthetic */ ap9(up9 up9Var, wl0 wl0Var, byte b) {
        this.a = b;
        this.b = up9Var;
        this.c = wl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl0 wl0Var = this.c;
        up9 up9Var = this.b;
        switch (b) {
            case 0:
                View J1 = up9Var.Q.J1(wl0Var);
                boolean z = J1 instanceof bs9;
                kr9 kr9Var = up9Var.Q;
                if (!z) {
                    kr9Var.h3.O(false);
                    break;
                } else {
                    ((bs9) J1).g(wl0Var, kr9Var.getMapDelegate());
                    break;
                }
            case 1:
                kr9 kr9Var2 = up9Var.Q;
                ArrayList arrayList = kr9.B4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                kr9Var2.e5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 2:
                up9Var.Q.f5(wl0Var, new TL_iv.pageBlockPreformatted());
                break;
            case 3:
                up9Var.Q.f5(wl0Var, new TL_iv.pageBlockFooter());
                break;
            case 4:
                up9Var.Q.f5(wl0Var, new TL_iv.pageBlockParagraph());
                break;
            case 5:
                kr9 kr9Var3 = up9Var.Q;
                ArrayList arrayList2 = kr9.B4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                kr9Var3.e5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 6:
                up9Var.Q.g5(wl0Var, 0);
                break;
            case 7:
                up9Var.Q.g5(wl0Var, 1);
                break;
            case 8:
                up9Var.Q.g5(wl0Var, 2);
                break;
            default:
                up9Var.Q.g5(wl0Var, 3);
                break;
        }
    }
}
