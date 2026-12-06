// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jp extends brc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jp(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // brc, arc
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ip) obj).b.E.setVisibility(0);
                break;
            case 1:
                tp tpVar = (tp) obj;
                tpVar.E.setVisibility(0);
                if (tpVar.E.getParent() instanceof View) {
                    View view = (View) tpVar.E.getParent();
                    WeakHashMap weakHashMap = gpc.a;
                    woc.c(view);
                    break;
                }
                break;
        }
    }

    @Override // arc
    public final void c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tp tpVar = ((ip) obj).b;
                tpVar.E.setAlpha(1.0f);
                tpVar.H.d(null);
                tpVar.H = null;
                break;
            case 1:
                tp tpVar2 = (tp) obj;
                tpVar2.E.setAlpha(1.0f);
                tpVar2.H.d(null);
                tpVar2.H = null;
                break;
            default:
                tp tpVar3 = (tp) ((fj2) obj).c;
                tpVar3.E.setVisibility(8);
                PopupWindow popupWindow = tpVar3.F;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (tpVar3.E.getParent() instanceof View) {
                    View view = (View) tpVar3.E.getParent();
                    WeakHashMap weakHashMap = gpc.a;
                    woc.c(view);
                }
                tpVar3.E.e();
                tpVar3.H.d(null);
                tpVar3.H = null;
                ViewGroup viewGroup = tpVar3.K;
                WeakHashMap weakHashMap2 = gpc.a;
                woc.c(viewGroup);
                break;
        }
    }
}
