// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class is0 extends lg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ps0 b;

    public /* synthetic */ is0(ps0 ps0Var, byte b) {
        this.a = b;
        this.b = ps0Var;
    }

    @Override // lg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, yg9 yg9Var) {
        byte b = this.a;
        ps0 ps0Var = this.b;
        switch (b) {
            case 0:
                if (!(view instanceof qsa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    qsa qsaVar = (qsa) view;
                    ps0Var.f.getClass();
                    int T = RecyclerView.T(qsaVar);
                    int i = ps0Var.h.J;
                    qsaVar.b0 = T < i;
                    int i2 = T % i;
                    qsaVar.W = i2 == 0;
                    qsaVar.a0 = i2 == i - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
            default:
                if (!(view instanceof qsa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    qsa qsaVar2 = (qsa) view;
                    ps0Var.r.getClass();
                    int T2 = RecyclerView.T(qsaVar2);
                    int i3 = ps0Var.s.J;
                    qsaVar2.b0 = T2 < i3;
                    int i4 = T2 % i3;
                    qsaVar2.W = i4 == 0;
                    qsaVar2.a0 = i4 == i3 - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
        }
    }
}
