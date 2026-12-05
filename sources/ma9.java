// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ma9 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za9 b;

    public /* synthetic */ ma9(za9 za9Var, byte b) {
        this.a = b;
        this.b = za9Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        za9 za9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = za9Var.d;
                za9Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof xa9)) {
                    ((xa9) view).f(((qa9) arrayList.get(S)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof xa9) {
                    xa9 xa9Var = (xa9) view;
                    wa9 wa9Var = xa9Var.b;
                    xa9Var.O = false;
                    wa9Var.setAlpha(1.0f);
                    if (!za9Var.O0) {
                        xa9Var.c();
                        break;
                    } else {
                        wa9Var.setScaleX(xa9Var.J * (xa9Var.x ? 0.76f : 1.0f));
                        wa9Var.setScaleY(xa9Var.J * (xa9Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
