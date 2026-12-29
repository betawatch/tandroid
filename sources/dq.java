// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dq extends yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yjf, xjf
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
                    WeakHashMap weakHashMap = cif.a;
                    shf.c(view);
                    break;
                }
                break;
        }
    }

    @Override // xjf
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
                nq nqVar3 = (nq) ((c57) obj).c;
                nqVar3.H.setVisibility(8);
                PopupWindow popupWindow = nqVar3.I;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (nqVar3.H.getParent() instanceof View) {
                    View view = (View) nqVar3.H.getParent();
                    WeakHashMap weakHashMap = cif.a;
                    shf.c(view);
                }
                nqVar3.H.e();
                nqVar3.K.d(null);
                nqVar3.K = null;
                ViewGroup viewGroup = nqVar3.N;
                WeakHashMap weakHashMap2 = cif.a;
                shf.c(viewGroup);
                break;
        }
    }
}
