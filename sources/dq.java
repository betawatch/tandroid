// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dq extends bgf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bgf, agf
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((cq) obj).b.H.setVisibility(0);
                break;
            case 1:
                nq nqVar = (nq) obj;
                nqVar.H.setVisibility(0);
                if (nqVar.H.getParent() instanceof View) {
                    View view = (View) nqVar.H.getParent();
                    WeakHashMap weakHashMap = fef.a;
                    vdf.c(view);
                    break;
                }
                break;
        }
    }

    @Override // agf
    public final void c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                nq nqVar = ((cq) obj).b;
                nqVar.H.setAlpha(1.0f);
                nqVar.K.d(null);
                nqVar.K = null;
                break;
            case 1:
                nq nqVar2 = (nq) obj;
                nqVar2.H.setAlpha(1.0f);
                nqVar2.K.d(null);
                nqVar2.K = null;
                break;
            default:
                nq nqVar3 = (nq) ((v37) obj).c;
                nqVar3.H.setVisibility(8);
                PopupWindow popupWindow = nqVar3.I;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (nqVar3.H.getParent() instanceof View) {
                    View view = (View) nqVar3.H.getParent();
                    WeakHashMap weakHashMap = fef.a;
                    vdf.c(view);
                }
                nqVar3.H.e();
                nqVar3.K.d(null);
                nqVar3.K = null;
                ViewGroup viewGroup = nqVar3.N;
                WeakHashMap weakHashMap2 = fef.a;
                vdf.c(viewGroup);
                break;
        }
    }
}
