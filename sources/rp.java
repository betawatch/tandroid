// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rp extends fmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rp(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fmc, emc
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((qp) obj).b.E.setVisibility(0);
                break;
            case 1:
                bq bqVar = (bq) obj;
                bqVar.E.setVisibility(0);
                if (bqVar.E.getParent() instanceof View) {
                    View view = (View) bqVar.E.getParent();
                    WeakHashMap weakHashMap = lkc.a;
                    bkc.c(view);
                    break;
                }
                break;
        }
    }

    @Override // emc
    public final void c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bq bqVar = ((qp) obj).b;
                bqVar.E.setAlpha(1.0f);
                bqVar.H.d(null);
                bqVar.H = null;
                break;
            case 1:
                bq bqVar2 = (bq) obj;
                bqVar2.E.setAlpha(1.0f);
                bqVar2.H.d(null);
                bqVar2.H = null;
                break;
            default:
                bq bqVar3 = (bq) ((nz6) obj).c;
                bqVar3.E.setVisibility(8);
                PopupWindow popupWindow = bqVar3.F;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (bqVar3.E.getParent() instanceof View) {
                    View view = (View) bqVar3.E.getParent();
                    WeakHashMap weakHashMap = lkc.a;
                    bkc.c(view);
                }
                bqVar3.E.e();
                bqVar3.H.d(null);
                bqVar3.H = null;
                ViewGroup viewGroup = bqVar3.K;
                WeakHashMap weakHashMap2 = lkc.a;
                bkc.c(viewGroup);
                break;
        }
    }
}
