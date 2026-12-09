// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hs0 extends sf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ os0 b;

    public /* synthetic */ hs0(os0 os0Var, byte b) {
        this.a = b;
        this.b = os0Var;
    }

    @Override // sf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, fg9 fg9Var) {
        byte b = this.a;
        os0 os0Var = this.b;
        switch (b) {
            case 0:
                if (!(view instanceof ora)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    ora oraVar = (ora) view;
                    os0Var.f.getClass();
                    int S = RecyclerView.S(oraVar);
                    int i = os0Var.h.J;
                    oraVar.b0 = S < i;
                    int i2 = S % i;
                    oraVar.W = i2 == 0;
                    oraVar.a0 = i2 == i - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
            default:
                if (!(view instanceof ora)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    ora oraVar2 = (ora) view;
                    os0Var.r.getClass();
                    int S2 = RecyclerView.S(oraVar2);
                    int i3 = os0Var.s.J;
                    oraVar2.b0 = S2 < i3;
                    int i4 = S2 % i3;
                    oraVar2.W = i4 == 0;
                    oraVar2.a0 = i4 == i3 - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
        }
    }
}
