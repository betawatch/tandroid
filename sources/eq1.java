// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq1 implements imc {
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
    @Override // imc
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
                pbb pbbVar = (pbb) obj2;
                bbb bbbVar = (bbb) obj;
                int childCount = pbbVar.T.getChildCount();
                while (true) {
                    pab pabVar = pbbVar.T;
                    if (i >= childCount) {
                        pabVar.setItemAnimator(null);
                        pbbVar.C0.e();
                        return null;
                    }
                    View childAt = pabVar.getChildAt(i);
                    if (childAt instanceof abb) {
                        abb abbVar = (abb) childAt;
                        if (abbVar.r == bbbVar) {
                            return abbVar;
                        }
                    }
                    i++;
                }
            default:
                kjc kjcVar = (kjc) obj2;
                Object obj3 = ((zhc) obj).H;
                ag9 ag9Var = kjcVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < kjcVar.E.size()) {
                        zhc G = kjcVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < ag9Var.getChildCount()) {
                        view = ag9Var.getChildAt(i);
                        int T = RecyclerView.T(view);
                        if (T != -1 && T == i2) {
                            if (view instanceof nbb) {
                                return null;
                            }
                            return (nbb) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof nbb) {
                }
                break;
        }
    }
}
