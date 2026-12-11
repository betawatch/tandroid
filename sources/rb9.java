// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb9 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec9 b;

    public /* synthetic */ rb9(ec9 ec9Var, byte b) {
        this.a = b;
        this.b = ec9Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        ec9 ec9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = ec9Var.d;
                ec9Var.b.getClass();
                int S = RecyclerView.S(view);
                if (S >= 0 && S < arrayList.size() && (view instanceof cc9)) {
                    ((cc9) view).f(((vb9) arrayList.get(S)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof cc9) {
                    cc9 cc9Var = (cc9) view;
                    bc9 bc9Var = cc9Var.b;
                    cc9Var.O = false;
                    bc9Var.setAlpha(1.0f);
                    if (!ec9Var.O0) {
                        cc9Var.c();
                        break;
                    } else {
                        bc9Var.setScaleX(cc9Var.J * (cc9Var.x ? 0.76f : 1.0f));
                        bc9Var.setScaleY(cc9Var.J * (cc9Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
