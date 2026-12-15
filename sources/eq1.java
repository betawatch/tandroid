// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq1 implements umc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eq1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // umc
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
                return ((gw1) obj2).B8((Context) obj);
            case 1:
                vbb vbbVar = (vbb) obj2;
                hbb hbbVar = (hbb) obj;
                int childCount = vbbVar.T.getChildCount();
                while (true) {
                    vab vabVar = vbbVar.T;
                    if (i >= childCount) {
                        vabVar.setItemAnimator(null);
                        vbbVar.C0.e();
                        return null;
                    }
                    View childAt = vabVar.getChildAt(i);
                    if (childAt instanceof gbb) {
                        gbb gbbVar = (gbb) childAt;
                        if (gbbVar.r == hbbVar) {
                            return gbbVar;
                        }
                    }
                    i++;
                }
            default:
                vjc vjcVar = (vjc) obj2;
                Object obj3 = ((kic) obj).H;
                gg9 gg9Var = vjcVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < vjcVar.E.size()) {
                        kic G = vjcVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < gg9Var.getChildCount()) {
                        view = gg9Var.getChildAt(i);
                        int T = RecyclerView.T(view);
                        if (T != -1 && T == i2) {
                            if (view instanceof tbb) {
                                return null;
                            }
                            return (tbb) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof tbb) {
                }
                break;
        }
    }
}
