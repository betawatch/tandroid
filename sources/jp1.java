// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp1 implements pjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // pjf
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
                return ((ku1) obj2).P8((Context) obj);
            case 1:
                tza tzaVar = (tza) obj2;
                hza hzaVar = (hza) obj;
                int childCount = tzaVar.W.getChildCount();
                while (true) {
                    eu5 eu5Var = tzaVar.W;
                    if (i >= childCount) {
                        eu5Var.setItemAnimator(null);
                        tzaVar.F0.e();
                        return null;
                    }
                    View childAt = eu5Var.getChildAt(i);
                    if (childAt instanceof yya) {
                        yya yyaVar = (yya) childAt;
                        if (yyaVar.r == hzaVar) {
                            return yyaVar;
                        }
                    }
                    i++;
                }
            default:
                jgf jgfVar = (jgf) obj2;
                Object obj3 = ((zef) obj).H;
                a89 a89Var = jgfVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < jgfVar.H.size()) {
                        zef G = jgfVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < a89Var.getChildCount()) {
                        view = a89Var.getChildAt(i);
                        int U = RecyclerView.U(view);
                        if (U != -1 && U == i2) {
                            if (view instanceof sza) {
                                return null;
                            }
                            return (sza) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof sza) {
                }
                break;
        }
    }
}
