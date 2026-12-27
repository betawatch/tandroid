// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sr1 implements ihe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sr1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // ihe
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
                return ((rx1) obj2).P8((Context) obj);
            case 1:
                elb elbVar = (elb) obj2;
                rkb rkbVar = (rkb) obj;
                int childCount = elbVar.W.getChildCount();
                while (true) {
                    fkb fkbVar = elbVar.W;
                    if (i >= childCount) {
                        fkbVar.setItemAnimator(null);
                        elbVar.F0.e();
                        return null;
                    }
                    View childAt = fkbVar.getChildAt(i);
                    if (childAt instanceof qkb) {
                        qkb qkbVar = (qkb) childAt;
                        if (qkbVar.r == rkbVar) {
                            return qkbVar;
                        }
                    }
                    i++;
                }
            default:
                wde wdeVar = (wde) obj2;
                Object obj3 = ((lce) obj).H;
                oo9 oo9Var = wdeVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < wdeVar.H.size()) {
                        lce G = wdeVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < oo9Var.getChildCount()) {
                        view = oo9Var.getChildAt(i);
                        int U = RecyclerView.U(view);
                        if (U != -1 && U == i2) {
                            if (view instanceof dlb) {
                                return null;
                            }
                            return (dlb) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof dlb) {
                }
                break;
        }
    }
}
