// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ar1 implements qvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ar1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // qvc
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
                return ((zw1) obj2).I8((Context) obj);
            case 1:
                njb njbVar = (njb) obj2;
                ajb ajbVar = (ajb) obj;
                int childCount = njbVar.W.getChildCount();
                while (true) {
                    oib oibVar = njbVar.W;
                    if (i >= childCount) {
                        oibVar.setItemAnimator(null);
                        njbVar.F0.e();
                        return null;
                    }
                    View childAt = oibVar.getChildAt(i);
                    if (childAt instanceof zib) {
                        zib zibVar = (zib) childAt;
                        if (zibVar.r == ajbVar) {
                            return zibVar;
                        }
                    }
                    i++;
                }
            default:
                ksc kscVar = (ksc) obj2;
                Object obj3 = ((zqc) obj).H;
                bn9 bn9Var = kscVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < kscVar.H.size()) {
                        zqc G = kscVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < bn9Var.getChildCount()) {
                        view = bn9Var.getChildAt(i);
                        int U = RecyclerView.U(view);
                        if (U != -1 && U == i2) {
                            if (view instanceof mjb) {
                                return null;
                            }
                            return (mjb) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof mjb) {
                }
                break;
        }
    }
}
