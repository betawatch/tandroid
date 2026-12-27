// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rr1 implements wfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rr1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // wfe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object run() {
        View view;
        byte b = this.a;
        int i = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return ((qx1) obj2).P8((Context) obj);
            case 1:
                fkb fkbVar = (fkb) obj2;
                sjb sjbVar = (sjb) obj;
                int childCount = fkbVar.W.getChildCount();
                while (true) {
                    gjb gjbVar = fkbVar.W;
                    if (i >= childCount) {
                        gjbVar.setItemAnimator(null);
                        fkbVar.F0.e();
                        return null;
                    }
                    View childAt = gjbVar.getChildAt(i);
                    if (childAt instanceof rjb) {
                        rjb rjbVar = (rjb) childAt;
                        if (rjbVar.r == sjbVar) {
                            return rjbVar;
                        }
                    }
                    i++;
                }
            default:
                kce kceVar = (kce) obj2;
                Object obj3 = ((zae) obj).H;
                pn9 pn9Var = kceVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < kceVar.H.size()) {
                        zae G = kceVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < pn9Var.getChildCount()) {
                        view = pn9Var.getChildAt(i);
                        int U = RecyclerView.U(view);
                        if (U != -1 && U == i2) {
                            if (view instanceof ekb) {
                                return null;
                            }
                            return (ekb) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof ekb) {
                }
                break;
        }
    }
}
