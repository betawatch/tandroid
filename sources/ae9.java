// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ae9 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne9 b;

    public /* synthetic */ ae9(ne9 ne9Var, byte b) {
        this.a = b;
        this.b = ne9Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        ne9 ne9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = ne9Var.d;
                ne9Var.b.getClass();
                int U = RecyclerView.U(view);
                if (U >= 0 && U < arrayList.size() && (view instanceof le9)) {
                    ((le9) view).f(((ee9) arrayList.get(U)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof le9) {
                    le9 le9Var = (le9) view;
                    ke9 ke9Var = le9Var.b;
                    le9Var.R = false;
                    ke9Var.setAlpha(1.0f);
                    if (!ne9Var.R0) {
                        le9Var.c();
                        break;
                    } else {
                        ke9Var.setScaleX(le9Var.M * (le9Var.x ? 0.76f : 1.0f));
                        ke9Var.setScaleY(le9Var.M * (le9Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
