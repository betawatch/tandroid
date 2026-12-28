// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hq1 implements v7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hq1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // v7f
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
                return ((yv1) obj2).P8((Context) obj);
            case 1:
                z9b z9bVar = (z9b) obj2;
                m9b m9bVar = (m9b) obj;
                int childCount = z9bVar.W.getChildCount();
                while (true) {
                    qz5 qz5Var = z9bVar.W;
                    if (i >= childCount) {
                        qz5Var.setItemAnimator(null);
                        z9bVar.F0.e();
                        return null;
                    }
                    View childAt = qz5Var.getChildAt(i);
                    if (childAt instanceof l9b) {
                        l9b l9bVar = (l9b) childAt;
                        if (l9bVar.r == m9bVar) {
                            return l9bVar;
                        }
                    }
                    i++;
                }
            default:
                o4f o4fVar = (o4f) obj2;
                Object obj3 = ((d3f) obj).H;
                kf9 kf9Var = o4fVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < o4fVar.H.size()) {
                        d3f G = o4fVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < kf9Var.getChildCount()) {
                        view = kf9Var.getChildAt(i);
                        int U = RecyclerView.U(view);
                        if (U != -1 && U == i2) {
                            if (view instanceof y9b) {
                                return null;
                            }
                            return (y9b) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof y9b) {
                }
                break;
        }
    }
}
