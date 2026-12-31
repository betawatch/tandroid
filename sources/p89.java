// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class p89 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c99 b;

    public /* synthetic */ p89(c99 c99Var, byte b) {
        this.a = b;
        this.b = c99Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        c99 c99Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = c99Var.d;
                c99Var.b.getClass();
                int U = RecyclerView.U(view);
                if (U >= 0 && U < arrayList.size() && (view instanceof a99)) {
                    ((a99) view).f(((t89) arrayList.get(U)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof a99) {
                    a99 a99Var = (a99) view;
                    z89 z89Var = a99Var.b;
                    a99Var.R = false;
                    z89Var.setAlpha(1.0f);
                    if (!c99Var.R0) {
                        a99Var.c();
                        break;
                    } else {
                        z89Var.setScaleX(a99Var.M * (a99Var.x ? 0.76f : 1.0f));
                        z89Var.setScaleY(a99Var.M * (a99Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
