// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue9 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf9 b;

    public /* synthetic */ ue9(hf9 hf9Var, byte b) {
        this.a = b;
        this.b = hf9Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        hf9 hf9Var = this.b;
        View view = (View) obj;
        switch (b) {
            case 0:
                ArrayList arrayList = hf9Var.d;
                hf9Var.b.getClass();
                int U = RecyclerView.U(view);
                if (U >= 0 && U < arrayList.size() && (view instanceof ff9)) {
                    ((ff9) view).f(((ye9) arrayList.get(U)).c, true);
                    break;
                }
                break;
            default:
                if (view instanceof ff9) {
                    ff9 ff9Var = (ff9) view;
                    ef9 ef9Var = ff9Var.b;
                    ff9Var.O = false;
                    ef9Var.setAlpha(1.0f);
                    if (!hf9Var.O0) {
                        ff9Var.c();
                        break;
                    } else {
                        ef9Var.setScaleX(ff9Var.J * (ff9Var.x ? 0.76f : 1.0f));
                        ef9Var.setScaleY(ff9Var.J * (ff9Var.x ? 0.76f : 1.0f));
                        break;
                    }
                }
                break;
        }
    }
}
