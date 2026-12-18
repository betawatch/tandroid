// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class sp extends x3d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sp(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // x3d, w3d
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((rp) obj).b.H.setVisibility(0);
                break;
            case 1:
                cq cqVar = (cq) obj;
                cqVar.H.setVisibility(0);
                if (cqVar.H.getParent() instanceof View) {
                    View view = (View) cqVar.H.getParent();
                    WeakHashMap weakHashMap = c2d.a;
                    s1d.c(view);
                    break;
                }
                break;
        }
    }

    @Override // w3d
    public final void c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cq cqVar = ((rp) obj).b;
                cqVar.H.setAlpha(1.0f);
                cqVar.K.d(null);
                cqVar.K = null;
                break;
            case 1:
                cq cqVar2 = (cq) obj;
                cqVar2.H.setAlpha(1.0f);
                cqVar2.K.d(null);
                cqVar2.K = null;
                break;
            default:
                cq cqVar3 = (cq) ((yk2) obj).c;
                cqVar3.H.setVisibility(8);
                PopupWindow popupWindow = cqVar3.I;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (cqVar3.H.getParent() instanceof View) {
                    View view = (View) cqVar3.H.getParent();
                    WeakHashMap weakHashMap = c2d.a;
                    s1d.c(view);
                }
                cqVar3.H.e();
                cqVar3.K.d(null);
                cqVar3.K = null;
                ViewGroup viewGroup = cqVar3.N;
                WeakHashMap weakHashMap2 = c2d.a;
                s1d.c(viewGroup);
                break;
        }
    }
}
