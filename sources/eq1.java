// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq1 implements pmc {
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
    @Override // pmc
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
                sbb sbbVar = (sbb) obj2;
                ebb ebbVar = (ebb) obj;
                int childCount = sbbVar.T.getChildCount();
                while (true) {
                    sab sabVar = sbbVar.T;
                    if (i >= childCount) {
                        sabVar.setItemAnimator(null);
                        sbbVar.C0.e();
                        return null;
                    }
                    View childAt = sabVar.getChildAt(i);
                    if (childAt instanceof dbb) {
                        dbb dbbVar = (dbb) childAt;
                        if (dbbVar.r == ebbVar) {
                            return dbbVar;
                        }
                    }
                    i++;
                }
            default:
                rjc rjcVar = (rjc) obj2;
                Object obj3 = ((gic) obj).H;
                dg9 dg9Var = rjcVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < rjcVar.E.size()) {
                        gic G = rjcVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < dg9Var.getChildCount()) {
                        view = dg9Var.getChildAt(i);
                        int T = RecyclerView.T(view);
                        if (T != -1 && T == i2) {
                            if (view instanceof qbb) {
                                return null;
                            }
                            return (qbb) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof qbb) {
                }
                break;
        }
    }
}
