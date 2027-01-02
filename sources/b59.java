// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class b59 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o59 b;

    public /* synthetic */ b59(o59 o59Var, byte b) {
        this.a = b;
        this.b = o59Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        o59 o59Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = o59Var.d;
                o59Var.b.getClass();
                int U = RecyclerView.U(view);
                if (U >= 0 && U < arrayList.size() && (view instanceof m59)) {
                    ((m59) view).f(((f59) arrayList.get(U)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof m59) {
                    m59 m59Var = (m59) view;
                    l59 l59Var = m59Var.b;
                    m59Var.R = false;
                    l59Var.setAlpha(1.0f);
                    if (!o59Var.R0) {
                        m59Var.c();
                        break;
                    } else {
                        l59Var.setScaleX(m59Var.M * (m59Var.x ? 0.76f : 1.0f));
                        l59Var.setScaleY(m59Var.M * (m59Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
