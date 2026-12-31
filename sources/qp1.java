// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp1 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // qjf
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
                return ((wu1) obj2).P8((Context) obj);
            case 1:
                t4b t4bVar = (t4b) obj2;
                g4b g4bVar = (g4b) obj;
                int childCount = t4bVar.W.getChildCount();
                while (true) {
                    gw5 gw5Var = t4bVar.W;
                    if (i >= childCount) {
                        gw5Var.setItemAnimator(null);
                        t4bVar.F0.e();
                        return null;
                    }
                    View childAt = gw5Var.getChildAt(i);
                    if (childAt instanceof x3b) {
                        x3b x3bVar = (x3b) childAt;
                        if (x3bVar.r == g4bVar) {
                            return x3bVar;
                        }
                    }
                    i++;
                }
            default:
                kgf kgfVar = (kgf) obj2;
                Object obj3 = ((aff) obj).H;
                rb9 rb9Var = kgfVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < kgfVar.H.size()) {
                        aff G = kgfVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < rb9Var.getChildCount()) {
                        view = rb9Var.getChildAt(i);
                        int U = RecyclerView.U(view);
                        if (U != -1 && U == i2) {
                            if (view instanceof s4b) {
                                return null;
                            }
                            return (s4b) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof s4b) {
                }
                break;
        }
    }
}
