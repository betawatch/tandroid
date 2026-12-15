// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc9 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gd9 b;

    public /* synthetic */ sc9(gd9 gd9Var, byte b) {
        this.a = b;
        this.b = gd9Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        gd9 gd9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = gd9Var.d;
                gd9Var.b.getClass();
                int T = RecyclerView.T(view);
                if (T >= 0 && T < arrayList.size() && (view instanceof ed9)) {
                    ((ed9) view).f(((xc9) arrayList.get(T)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof ed9) {
                    ed9 ed9Var = (ed9) view;
                    dd9 dd9Var = ed9Var.b;
                    ed9Var.O = false;
                    dd9Var.setAlpha(1.0f);
                    if (!gd9Var.O0) {
                        ed9Var.c();
                        break;
                    } else {
                        dd9Var.setScaleX(ed9Var.J * (ed9Var.x ? 0.76f : 1.0f));
                        dd9Var.setScaleY(ed9Var.J * (ed9Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
