// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq1 implements ekc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dq1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // ekc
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
                return ((gw1) obj2).E8((Context) obj);
            case 1:
                l9b l9bVar = (l9b) obj2;
                x8b x8bVar = (x8b) obj;
                int childCount = l9bVar.T.getChildCount();
                while (true) {
                    l8b l8bVar = l9bVar.T;
                    if (i >= childCount) {
                        l8bVar.setItemAnimator(null);
                        l9bVar.C0.e();
                        return null;
                    }
                    View childAt = l8bVar.getChildAt(i);
                    if (childAt instanceof w8b) {
                        w8b w8bVar = (w8b) childAt;
                        if (w8bVar.r == x8bVar) {
                            return w8bVar;
                        }
                    }
                    i++;
                }
            default:
                hhc hhcVar = (hhc) obj2;
                Object obj3 = ((yfc) obj).H;
                ce9 ce9Var = hhcVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < hhcVar.E.size()) {
                        yfc G = hhcVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < ce9Var.getChildCount()) {
                        view = ce9Var.getChildAt(i);
                        int S = RecyclerView.S(view);
                        if (S != -1 && S == i2) {
                            if (view instanceof j9b) {
                                return null;
                            }
                            return (j9b) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof j9b) {
                }
                break;
        }
    }
}
