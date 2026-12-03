// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e99 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s99 b;

    public /* synthetic */ e99(s99 s99Var, byte b) {
        this.a = b;
        this.b = s99Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        s99 s99Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = s99Var.d;
                s99Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof q99)) {
                    ((q99) view).f(((i99) arrayList.get(S)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof q99) {
                    q99 q99Var = (q99) view;
                    p99 p99Var = q99Var.b;
                    q99Var.O = false;
                    p99Var.setAlpha(1.0f);
                    if (!s99Var.O0) {
                        q99Var.c();
                        break;
                    } else {
                        p99Var.setScaleX(q99Var.J * (q99Var.x ? 0.76f : 1.0f));
                        p99Var.setScaleY(q99Var.J * (q99Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
