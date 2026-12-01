// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class kr0 extends ic9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr0 b;

    public /* synthetic */ kr0(rr0 rr0Var, byte b) {
        this.a = b;
        this.b = rr0Var;
    }

    @Override // ic9
    public final void d(Rect rect, View view, RecyclerView recyclerView, wc9 wc9Var) {
        byte b = this.a;
        rr0 rr0Var = this.b;
        switch (b) {
            case 0:
                if (!(view instanceof joa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    joa joaVar = (joa) view;
                    rr0Var.f.getClass();
                    int S = RecyclerView.S(joaVar);
                    int i = rr0Var.h.J;
                    joaVar.b0 = S < i;
                    int i2 = S % i;
                    joaVar.W = i2 == 0;
                    joaVar.a0 = i2 == i - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
            default:
                if (!(view instanceof joa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    joa joaVar2 = (joa) view;
                    rr0Var.r.getClass();
                    int S2 = RecyclerView.S(joaVar2);
                    int i3 = rr0Var.s.J;
                    joaVar2.b0 = S2 < i3;
                    int i4 = S2 % i3;
                    joaVar2.W = i4 == 0;
                    joaVar2.a0 = i4 == i3 - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
        }
    }
}
