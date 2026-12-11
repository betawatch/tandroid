// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qp extends krc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qp(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // krc, jrc
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pp) obj).b.E.setVisibility(0);
                break;
            case 1:
                aq aqVar = (aq) obj;
                aqVar.E.setVisibility(0);
                if (aqVar.E.getParent() instanceof View) {
                    View view = (View) aqVar.E.getParent();
                    WeakHashMap weakHashMap = qpc.a;
                    gpc.c(view);
                    break;
                }
                break;
        }
    }

    @Override // jrc
    public final void c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                aq aqVar = ((pp) obj).b;
                aqVar.E.setAlpha(1.0f);
                aqVar.H.d(null);
                aqVar.H = null;
                break;
            case 1:
                aq aqVar2 = (aq) obj;
                aqVar2.E.setAlpha(1.0f);
                aqVar2.H.d(null);
                aqVar2.H = null;
                break;
            default:
                aq aqVar3 = (aq) ((jj2) obj).c;
                aqVar3.E.setVisibility(8);
                PopupWindow popupWindow = aqVar3.F;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (aqVar3.E.getParent() instanceof View) {
                    View view = (View) aqVar3.E.getParent();
                    WeakHashMap weakHashMap = qpc.a;
                    gpc.c(view);
                }
                aqVar3.E.e();
                aqVar3.H.d(null);
                aqVar3.H = null;
                ViewGroup viewGroup = aqVar3.K;
                WeakHashMap weakHashMap2 = qpc.a;
                gpc.c(viewGroup);
                break;
        }
    }
}
