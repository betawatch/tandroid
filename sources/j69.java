// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j69 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x69 b;

    public /* synthetic */ j69(x69 x69Var, byte b) {
        this.a = b;
        this.b = x69Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        x69 x69Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = x69Var.d;
                x69Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof v69)) {
                    ((v69) view).f(((n69) arrayList.get(S)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof v69) {
                    v69 v69Var = (v69) view;
                    u69 u69Var = v69Var.b;
                    v69Var.O = false;
                    u69Var.setAlpha(1.0f);
                    if (!x69Var.O0) {
                        v69Var.c();
                        break;
                    } else {
                        u69Var.setScaleX(v69Var.J * (v69Var.x ? 0.76f : 1.0f));
                        u69Var.setScaleY(v69Var.J * (v69Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
