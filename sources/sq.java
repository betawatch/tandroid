// default package

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sq extends h6d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // h6d, g6d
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
                    WeakHashMap weakHashMap = m4d.a;
                    c4d.c(view);
                    break;
                }
                break;
        }
    }

    @Override // g6d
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
                cr crVar3 = (cr) ((ab7) obj).c;
                crVar3.H.setVisibility(8);
                PopupWindow popupWindow = crVar3.I;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (crVar3.H.getParent() instanceof View) {
                    View view = (View) crVar3.H.getParent();
                    WeakHashMap weakHashMap = m4d.a;
                    c4d.c(view);
                }
                crVar3.H.e();
                crVar3.K.d(null);
                crVar3.K = null;
                ViewGroup viewGroup = crVar3.N;
                WeakHashMap weakHashMap2 = m4d.a;
                c4d.c(viewGroup);
                break;
        }
    }
}
