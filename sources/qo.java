// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qo extends goc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qo(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // goc, foc
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((po) obj).b.E.setVisibility(0);
                break;
            case 1:
                ap apVar = (ap) obj;
                apVar.E.setVisibility(0);
                if (apVar.E.getParent() instanceof View) {
                    View view = (View) apVar.E.getParent();
                    WeakHashMap weakHashMap = lmc.a;
                    bmc.c(view);
                    break;
                }
                break;
        }
    }

    @Override // foc
    public final void c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ap apVar = ((po) obj).b;
                apVar.E.setAlpha(1.0f);
                apVar.H.d(null);
                apVar.H = null;
                break;
            case 1:
                ap apVar2 = (ap) obj;
                apVar2.E.setAlpha(1.0f);
                apVar2.H.d(null);
                apVar2.H = null;
                break;
            default:
                ap apVar3 = (ap) ((ni2) obj).c;
                apVar3.E.setVisibility(8);
                PopupWindow popupWindow = apVar3.F;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (apVar3.E.getParent() instanceof View) {
                    View view = (View) apVar3.E.getParent();
                    WeakHashMap weakHashMap = lmc.a;
                    bmc.c(view);
                }
                apVar3.E.e();
                apVar3.H.d(null);
                apVar3.H = null;
                ViewGroup viewGroup = apVar3.K;
                WeakHashMap weakHashMap2 = lmc.a;
                bmc.c(viewGroup);
                break;
        }
    }
}
