// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq1 implements pkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fq1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // pkc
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
                return ((hw1) obj2).F8((Context) obj);
            case 1:
                cab cabVar = (cab) obj2;
                o9b o9bVar = (o9b) obj;
                int childCount = cabVar.T.getChildCount();
                while (true) {
                    c9b c9bVar = cabVar.T;
                    if (i >= childCount) {
                        c9bVar.setItemAnimator(null);
                        cabVar.C0.e();
                        return null;
                    }
                    View childAt = c9bVar.getChildAt(i);
                    if (childAt instanceof n9b) {
                        n9b n9bVar = (n9b) childAt;
                        if (n9bVar.r == o9bVar) {
                            return n9bVar;
                        }
                    }
                    i++;
                }
            default:
                rhc rhcVar = (rhc) obj2;
                Object obj3 = ((ggc) obj).H;
                ye9 ye9Var = rhcVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < rhcVar.E.size()) {
                        ggc G = rhcVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < ye9Var.getChildCount()) {
                        view = ye9Var.getChildAt(i);
                        int S = RecyclerView.S(view);
                        if (S != -1 && S == i2) {
                            if (view instanceof aab) {
                                return null;
                            }
                            return (aab) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof aab) {
                }
                break;
        }
    }
}
