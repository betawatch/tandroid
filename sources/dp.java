// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class dp extends epc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dp(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // epc, dpc
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((cp) obj).b.E.setVisibility(0);
                break;
            case 1:
                np npVar = (np) obj;
                npVar.E.setVisibility(0);
                if (npVar.E.getParent() instanceof View) {
                    View view = (View) npVar.E.getParent();
                    WeakHashMap weakHashMap = jnc.a;
                    zmc.c(view);
                    break;
                }
                break;
        }
    }

    @Override // dpc
    public final void c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                np npVar = ((cp) obj).b;
                npVar.E.setAlpha(1.0f);
                npVar.H.d(null);
                npVar.H = null;
                break;
            case 1:
                np npVar2 = (np) obj;
                npVar2.E.setAlpha(1.0f);
                npVar2.H.d(null);
                npVar2.H = null;
                break;
            default:
                np npVar3 = (np) ((aj2) obj).c;
                npVar3.E.setVisibility(8);
                PopupWindow popupWindow = npVar3.F;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (npVar3.E.getParent() instanceof View) {
                    View view = (View) npVar3.E.getParent();
                    WeakHashMap weakHashMap = jnc.a;
                    zmc.c(view);
                }
                npVar3.E.e();
                npVar3.H.d(null);
                npVar3.H = null;
                ViewGroup viewGroup = npVar3.K;
                WeakHashMap weakHashMap2 = jnc.a;
                zmc.c(viewGroup);
                break;
        }
    }
}
