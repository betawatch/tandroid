// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l89 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y89 b;

    public /* synthetic */ l89(y89 y89Var, byte b) {
        this.a = b;
        this.b = y89Var;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        y89 y89Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = y89Var.d;
                y89Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof w89)) {
                    ((w89) view).f(((p89) arrayList.get(S)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof w89) {
                    w89 w89Var = (w89) view;
                    v89 v89Var = w89Var.b;
                    w89Var.O = false;
                    v89Var.setAlpha(1.0f);
                    if (!y89Var.O0) {
                        w89Var.c();
                        break;
                    } else {
                        v89Var.setScaleX(w89Var.J * (w89Var.x ? 0.76f : 1.0f));
                        v89Var.setScaleY(w89Var.J * (w89Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
