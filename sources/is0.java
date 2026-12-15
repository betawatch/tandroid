// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class is0 extends og9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ps0 b;

    public /* synthetic */ is0(ps0 ps0Var, byte b) {
        this.a = b;
        this.b = ps0Var;
    }

    @Override // og9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bh9 bh9Var) {
        byte b = this.a;
        ps0 ps0Var = this.b;
        switch (b) {
            case 0:
                if (!(view instanceof tsa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    tsa tsaVar = (tsa) view;
                    ps0Var.f.getClass();
                    int T = RecyclerView.T(tsaVar);
                    int i = ps0Var.h.J;
                    tsaVar.b0 = T < i;
                    int i2 = T % i;
                    tsaVar.W = i2 == 0;
                    tsaVar.a0 = i2 == i - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
            default:
                if (!(view instanceof tsa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    tsa tsaVar2 = (tsa) view;
                    ps0Var.r.getClass();
                    int T2 = RecyclerView.T(tsaVar2);
                    int i3 = ps0Var.s.J;
                    tsaVar2.b0 = T2 < i3;
                    int i4 = T2 % i3;
                    tsaVar2.W = i4 == 0;
                    tsaVar2.a0 = i4 == i3 - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
        }
    }
}
