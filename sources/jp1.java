// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp1 implements nhc {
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
    @Override // nhc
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
                return ((ov1) obj2).E8((Context) obj);
            case 1:
                w6b w6bVar = (w6b) obj2;
                i6b i6bVar = (i6b) obj;
                int childCount = w6bVar.T.getChildCount();
                while (true) {
                    v5b v5bVar = w6bVar.T;
                    if (i >= childCount) {
                        v5bVar.setItemAnimator(null);
                        w6bVar.C0.e();
                        return null;
                    }
                    View childAt = v5bVar.getChildAt(i);
                    if (childAt instanceof h6b) {
                        h6b h6bVar = (h6b) childAt;
                        if (h6bVar.r == i6bVar) {
                            return h6bVar;
                        }
                    }
                    i++;
                }
            default:
                qec qecVar = (qec) obj2;
                Object obj3 = ((hdc) obj).H;
                ub9 ub9Var = qecVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < qecVar.E.size()) {
                        hdc G = qecVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < ub9Var.getChildCount()) {
                        view = ub9Var.getChildAt(i);
                        int S = RecyclerView.S(view);
                        if (S != -1 && S == i2) {
                            if (view instanceof u6b) {
                                return null;
                            }
                            return (u6b) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof u6b) {
                }
                break;
        }
    }
}
