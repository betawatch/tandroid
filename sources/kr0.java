// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kr0 extends hc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr0 b;

    public /* synthetic */ kr0(rr0 rr0Var, byte b) {
        this.a = b;
        this.b = rr0Var;
    }

    @Override // hc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, vc9 vc9Var) {
        byte b = this.a;
        rr0 rr0Var = this.b;
        switch (b) {
            case 0:
                if (!(view instanceof ioa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    ioa ioaVar = (ioa) view;
                    rr0Var.f.getClass();
                    int S = RecyclerView.S(ioaVar);
                    int i = rr0Var.h.J;
                    ioaVar.b0 = S < i;
                    int i2 = S % i;
                    ioaVar.W = i2 == 0;
                    ioaVar.a0 = i2 == i - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
            default:
                if (!(view instanceof ioa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    ioa ioaVar2 = (ioa) view;
                    rr0Var.r.getClass();
                    int S2 = RecyclerView.S(ioaVar2);
                    int i3 = rr0Var.s.J;
                    ioaVar2.b0 = S2 < i3;
                    int i4 = S2 % i3;
                    ioaVar2.W = i4 == 0;
                    ioaVar2.a0 = i4 == i3 - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
        }
    }
}
