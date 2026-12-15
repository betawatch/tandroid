// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq1 implements rmc {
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
    @Override // rmc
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
                tbb tbbVar = (tbb) obj2;
                fbb fbbVar = (fbb) obj;
                int childCount = tbbVar.T.getChildCount();
                while (true) {
                    tab tabVar = tbbVar.T;
                    if (i >= childCount) {
                        tabVar.setItemAnimator(null);
                        tbbVar.C0.e();
                        return null;
                    }
                    View childAt = tabVar.getChildAt(i);
                    if (childAt instanceof ebb) {
                        ebb ebbVar = (ebb) childAt;
                        if (ebbVar.r == fbbVar) {
                            return ebbVar;
                        }
                    }
                    i++;
                }
            default:
                tjc tjcVar = (tjc) obj2;
                Object obj3 = ((iic) obj).H;
                eg9 eg9Var = tjcVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < tjcVar.E.size()) {
                        iic G = tjcVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < eg9Var.getChildCount()) {
                        view = eg9Var.getChildAt(i);
                        int T = RecyclerView.T(view);
                        if (T != -1 && T == i2) {
                            if (view instanceof rbb) {
                                return null;
                            }
                            return (rbb) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof rbb) {
                }
                break;
        }
    }
}
