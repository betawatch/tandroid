// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic9 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vc9 b;

    public /* synthetic */ ic9(vc9 vc9Var, byte b) {
        this.a = b;
        this.b = vc9Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        vc9 vc9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = vc9Var.d;
                vc9Var.b.getClass();
                int U = RecyclerView.U(view);
                if (U >= 0 && U < arrayList.size() && (view instanceof tc9)) {
                    ((tc9) view).f(((mc9) arrayList.get(U)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof tc9) {
                    tc9 tc9Var = (tc9) view;
                    sc9 sc9Var = tc9Var.b;
                    tc9Var.R = false;
                    sc9Var.setAlpha(1.0f);
                    if (!vc9Var.R0) {
                        tc9Var.c();
                        break;
                    } else {
                        sc9Var.setScaleX(tc9Var.M * (tc9Var.x ? 0.76f : 1.0f));
                        sc9Var.setScaleY(tc9Var.M * (tc9Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
