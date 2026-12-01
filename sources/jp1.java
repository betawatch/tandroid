// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp1 implements khc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // khc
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
                return ((ov1) obj2).D8((Context) obj);
            case 1:
                v6b v6bVar = (v6b) obj2;
                h6b h6bVar = (h6b) obj;
                int childCount = v6bVar.T.getChildCount();
                while (true) {
                    u5b u5bVar = v6bVar.T;
                    if (i >= childCount) {
                        u5bVar.setItemAnimator(null);
                        v6bVar.C0.e();
                        return null;
                    }
                    View childAt = u5bVar.getChildAt(i);
                    if (childAt instanceof g6b) {
                        g6b g6bVar = (g6b) childAt;
                        if (g6bVar.r == h6bVar) {
                            return g6bVar;
                        }
                    }
                    i++;
                }
            default:
                oec oecVar = (oec) obj2;
                Object obj3 = ((fdc) obj).H;
                tb9 tb9Var = oecVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < oecVar.E.size()) {
                        fdc G = oecVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < tb9Var.getChildCount()) {
                        view = tb9Var.getChildAt(i);
                        int S = RecyclerView.S(view);
                        if (S != -1 && S == i2) {
                            if (view instanceof t6b) {
                                return null;
                            }
                            return (t6b) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof t6b) {
                }
                break;
        }
    }
}
