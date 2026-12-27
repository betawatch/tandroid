// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qq extends yne {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yne, xne
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((pq) obj).b.H.setVisibility(0);
                break;
            case 1:
                ar arVar = (ar) obj;
                arVar.H.setVisibility(0);
                if (arVar.H.getParent() instanceof View) {
                    View view = (View) arVar.H.getParent();
                    WeakHashMap weakHashMap = dme.a;
                    tle.c(view);
                    break;
                }
                break;
        }
    }

    @Override // xne
    public final void c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ar arVar = ((pq) obj).b;
                arVar.H.setAlpha(1.0f);
                arVar.K.d(null);
                arVar.K = null;
                break;
            case 1:
                ar arVar2 = (ar) obj;
                arVar2.H.setAlpha(1.0f);
                arVar2.K.d(null);
                arVar2.K = null;
                break;
            default:
                ar arVar3 = (ar) ((ea7) obj).c;
                arVar3.H.setVisibility(8);
                PopupWindow popupWindow = arVar3.I;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (arVar3.H.getParent() instanceof View) {
                    View view = (View) arVar3.H.getParent();
                    WeakHashMap weakHashMap = dme.a;
                    tle.c(view);
                }
                arVar3.H.e();
                arVar3.K.d(null);
                arVar3.K = null;
                ViewGroup viewGroup = arVar3.N;
                WeakHashMap weakHashMap2 = dme.a;
                tle.c(viewGroup);
                break;
        }
    }
}
