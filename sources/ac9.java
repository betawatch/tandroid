// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ac9 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nc9 b;

    public /* synthetic */ ac9(nc9 nc9Var, byte b) {
        this.a = b;
        this.b = nc9Var;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        nc9 nc9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = nc9Var.d;
                nc9Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof lc9)) {
                    ((lc9) view).f(((ec9) arrayList.get(S)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof lc9) {
                    lc9 lc9Var = (lc9) view;
                    kc9 kc9Var = lc9Var.b;
                    lc9Var.O = false;
                    kc9Var.setAlpha(1.0f);
                    if (!nc9Var.O0) {
                        lc9Var.c();
                        break;
                    } else {
                        kc9Var.setScaleX(lc9Var.J * (lc9Var.x ? 0.76f : 1.0f));
                        kc9Var.setScaleY(lc9Var.J * (lc9Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
