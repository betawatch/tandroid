// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uj9 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk9 b;

    public /* synthetic */ uj9(hk9 hk9Var, byte b) {
        this.a = b;
        this.b = hk9Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        hk9 hk9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = hk9Var.d;
                hk9Var.b.getClass();
                int U = RecyclerView.U(view);
                if (U >= 0 && U < arrayList.size() && (view instanceof fk9)) {
                    ((fk9) view).f(((yj9) arrayList.get(U)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof fk9) {
                    fk9 fk9Var = (fk9) view;
                    ek9 ek9Var = fk9Var.b;
                    fk9Var.R = false;
                    ek9Var.setAlpha(1.0f);
                    if (!hk9Var.R0) {
                        fk9Var.c();
                        break;
                    } else {
                        ek9Var.setScaleX(fk9Var.M * (fk9Var.x ? 0.76f : 1.0f));
                        ek9Var.setScaleY(fk9Var.M * (fk9Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
