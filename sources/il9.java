// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class il9 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vl9 b;

    public /* synthetic */ il9(vl9 vl9Var, byte b) {
        this.a = b;
        this.b = vl9Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        vl9 vl9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = vl9Var.d;
                vl9Var.b.getClass();
                int U = RecyclerView.U(view);
                if (U >= 0 && U < arrayList.size() && (view instanceof tl9)) {
                    ((tl9) view).f(((ml9) arrayList.get(U)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof tl9) {
                    tl9 tl9Var = (tl9) view;
                    sl9 sl9Var = tl9Var.b;
                    tl9Var.R = false;
                    sl9Var.setAlpha(1.0f);
                    if (!vl9Var.R0) {
                        tl9Var.c();
                        break;
                    } else {
                        sl9Var.setScaleX(tl9Var.M * (tl9Var.x ? 0.76f : 1.0f));
                        sl9Var.setScaleY(tl9Var.M * (tl9Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
