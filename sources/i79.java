// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i79 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w79 b;

    public /* synthetic */ i79(w79 w79Var, byte b) {
        this.a = b;
        this.b = w79Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        w79 w79Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = w79Var.d;
                w79Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof u79)) {
                    ((u79) view).f(((m79) arrayList.get(S)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof u79) {
                    u79 u79Var = (u79) view;
                    t79 t79Var = u79Var.b;
                    u79Var.O = false;
                    t79Var.setAlpha(1.0f);
                    if (!w79Var.O0) {
                        u79Var.c();
                        break;
                    } else {
                        t79Var.setScaleX(u79Var.J * (u79Var.x ? 0.76f : 1.0f));
                        t79Var.setScaleY(u79Var.J * (u79Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
