// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d99 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q99 b;

    public /* synthetic */ d99(q99 q99Var, byte b) {
        this.a = b;
        this.b = q99Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        q99 q99Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = q99Var.d;
                q99Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof o99)) {
                    ((o99) view).f(((h99) arrayList.get(S)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof o99) {
                    o99 o99Var = (o99) view;
                    n99 n99Var = o99Var.b;
                    o99Var.O = false;
                    n99Var.setAlpha(1.0f);
                    if (!q99Var.O0) {
                        o99Var.c();
                        break;
                    } else {
                        n99Var.setScaleX(o99Var.J * (o99Var.x ? 0.76f : 1.0f));
                        n99Var.setScaleY(o99Var.J * (o99Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
