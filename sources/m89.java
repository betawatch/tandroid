// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m89 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a99 b;

    public /* synthetic */ m89(a99 a99Var, byte b) {
        this.a = b;
        this.b = a99Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        a99 a99Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = a99Var.d;
                a99Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof y89)) {
                    ((y89) view).f(((q89) arrayList.get(S)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof y89) {
                    y89 y89Var = (y89) view;
                    x89 x89Var = y89Var.b;
                    y89Var.O = false;
                    x89Var.setAlpha(1.0f);
                    if (!a99Var.O0) {
                        y89Var.c();
                        break;
                    } else {
                        x89Var.setScaleX(y89Var.J * (y89Var.x ? 0.76f : 1.0f));
                        x89Var.setScaleY(y89Var.J * (y89Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
