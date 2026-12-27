// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jk9 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk9 b;

    public /* synthetic */ jk9(wk9 wk9Var, byte b) {
        this.a = b;
        this.b = wk9Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        wk9 wk9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = wk9Var.d;
                wk9Var.b.getClass();
                int U = RecyclerView.U(view);
                if (U >= 0 && U < arrayList.size() && (view instanceof uk9)) {
                    ((uk9) view).f(((nk9) arrayList.get(U)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof uk9) {
                    uk9 uk9Var = (uk9) view;
                    tk9 tk9Var = uk9Var.b;
                    uk9Var.R = false;
                    tk9Var.setAlpha(1.0f);
                    if (!wk9Var.R0) {
                        uk9Var.c();
                        break;
                    } else {
                        tk9Var.setScaleX(uk9Var.M * (uk9Var.x ? 0.76f : 1.0f));
                        tk9Var.setScaleY(uk9Var.M * (uk9Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
