// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jq1 implements mbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jq1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // mbf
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
                sbb sbbVar = (sbb) obj2;
                fbb fbbVar = (fbb) obj;
                int childCount = sbbVar.W.getChildCount();
                while (true) {
                    rz5 rz5Var = sbbVar.W;
                    if (i >= childCount) {
                        rz5Var.setItemAnimator(null);
                        sbbVar.F0.e();
                        return null;
                    }
                    View childAt = rz5Var.getChildAt(i);
                    if (childAt instanceof ebb) {
                        ebb ebbVar = (ebb) childAt;
                        if (ebbVar.r == fbbVar) {
                            return ebbVar;
                        }
                    }
                    i++;
                }
            default:
                f8f f8fVar = (f8f) obj2;
                Object obj3 = ((v6f) obj).H;
                ch9 ch9Var = f8fVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < f8fVar.H.size()) {
                        v6f G = f8fVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < ch9Var.getChildCount()) {
                        view = ch9Var.getChildAt(i);
                        int U = RecyclerView.U(view);
                        if (U != -1 && U == i2) {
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
