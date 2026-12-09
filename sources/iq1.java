// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iq1 implements ykc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ iq1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // ykc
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
                return ((kw1) obj2).E8((Context) obj);
            case 1:
                hab habVar = (hab) obj2;
                t9b t9bVar = (t9b) obj;
                int childCount = habVar.T.getChildCount();
                while (true) {
                    h9b h9bVar = habVar.T;
                    if (i >= childCount) {
                        h9bVar.setItemAnimator(null);
                        habVar.C0.e();
                        return null;
                    }
                    View childAt = h9bVar.getChildAt(i);
                    if (childAt instanceof s9b) {
                        s9b s9bVar = (s9b) childAt;
                        if (s9bVar.r == t9bVar) {
                            return s9bVar;
                        }
                    }
                    i++;
                }
            default:
                bic bicVar = (bic) obj2;
                Object obj3 = ((sgc) obj).H;
                hf9 hf9Var = bicVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < bicVar.E.size()) {
                        sgc G = bicVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < hf9Var.getChildCount()) {
                        view = hf9Var.getChildAt(i);
                        int S = RecyclerView.S(view);
                        if (S != -1 && S == i2) {
                            if (view instanceof fab) {
                                return null;
                            }
                            return (fab) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof fab) {
                }
                break;
        }
    }
}
