// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq1 implements upc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bq1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // upc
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
                return ((zv1) obj2).D8((Context) obj);
            case 1:
                pdb pdbVar = (pdb) obj2;
                bdb bdbVar = (bdb) obj;
                int childCount = pdbVar.T.getChildCount();
                while (true) {
                    pcb pcbVar = pdbVar.T;
                    if (i >= childCount) {
                        pcbVar.setItemAnimator(null);
                        pdbVar.C0.e();
                        return null;
                    }
                    View childAt = pcbVar.getChildAt(i);
                    if (childAt instanceof adb) {
                        adb adbVar = (adb) childAt;
                        if (adbVar.r == bdbVar) {
                            return adbVar;
                        }
                    }
                    i++;
                }
            default:
                jmc jmcVar = (jmc) obj2;
                Object obj3 = ((ykc) obj).H;
                bi9 bi9Var = jmcVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < jmcVar.E.size()) {
                        ykc G = jmcVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < bi9Var.getChildCount()) {
                        view = bi9Var.getChildAt(i);
                        int U = RecyclerView.U(view);
                        if (U != -1 && U == i2) {
                            if (view instanceof ndb) {
                                return null;
                            }
                            return (ndb) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof ndb) {
                }
                break;
        }
    }
}
