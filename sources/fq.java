// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fq extends csf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // csf, bsf
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((eq) obj).b.H.setVisibility(0);
                break;
            case 1:
                pq pqVar = (pq) obj;
                pqVar.H.setVisibility(0);
                if (pqVar.H.getParent() instanceof View) {
                    View view = (View) pqVar.H.getParent();
                    WeakHashMap weakHashMap = fqf.a;
                    vpf.c(view);
                    break;
                }
                break;
        }
    }

    @Override // bsf
    public final void c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pq pqVar = ((eq) obj).b;
                pqVar.H.setAlpha(1.0f);
                pqVar.K.d(null);
                pqVar.K = null;
                break;
            case 1:
                pq pqVar2 = (pq) obj;
                pqVar2.H.setAlpha(1.0f);
                pqVar2.K.d(null);
                pqVar2.K = null;
                break;
            default:
                pq pqVar3 = (pq) ((e17) obj).c;
                pqVar3.H.setVisibility(8);
                PopupWindow popupWindow = pqVar3.I;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (pqVar3.H.getParent() instanceof View) {
                    View view = (View) pqVar3.H.getParent();
                    WeakHashMap weakHashMap = fqf.a;
                    vpf.c(view);
                }
                pqVar3.H.e();
                pqVar3.K.d(null);
                pqVar3.K = null;
                ViewGroup viewGroup = pqVar3.N;
                WeakHashMap weakHashMap2 = fqf.a;
                vpf.c(viewGroup);
                break;
        }
    }
}
