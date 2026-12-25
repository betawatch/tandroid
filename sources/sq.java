// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sq extends w4d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // w4d, v4d
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((rq) obj).b.H.setVisibility(0);
                break;
            case 1:
                cr crVar = (cr) obj;
                crVar.H.setVisibility(0);
                if (crVar.H.getParent() instanceof View) {
                    View view = (View) crVar.H.getParent();
                    WeakHashMap weakHashMap = b3d.a;
                    r2d.c(view);
                    break;
                }
                break;
        }
    }

    @Override // v4d
    public final void c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cr crVar = ((rq) obj).b;
                crVar.H.setAlpha(1.0f);
                crVar.K.d(null);
                crVar.K = null;
                break;
            case 1:
                cr crVar2 = (cr) obj;
                crVar2.H.setAlpha(1.0f);
                crVar2.K.d(null);
                crVar2.K = null;
                break;
            default:
                cr crVar3 = (cr) ((la7) obj).c;
                crVar3.H.setVisibility(8);
                PopupWindow popupWindow = crVar3.I;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (crVar3.H.getParent() instanceof View) {
                    View view = (View) crVar3.H.getParent();
                    WeakHashMap weakHashMap = b3d.a;
                    r2d.c(view);
                }
                crVar3.H.e();
                crVar3.K.d(null);
                crVar3.K = null;
                ViewGroup viewGroup = crVar3.N;
                WeakHashMap weakHashMap2 = b3d.a;
                r2d.c(viewGroup);
                break;
        }
    }
}
