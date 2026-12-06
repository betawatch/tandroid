// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cs0 extends oe9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ js0 b;

    public /* synthetic */ cs0(js0 js0Var, byte b) {
        this.a = b;
        this.b = js0Var;
    }

    @Override // oe9
    public final void d(Rect rect, View view, RecyclerView recyclerView, bf9 bf9Var) {
        byte b = this.a;
        js0 js0Var = this.b;
        switch (b) {
            case 0:
                if (!(view instanceof sqa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    sqa sqaVar = (sqa) view;
                    js0Var.f.getClass();
                    int S = RecyclerView.S(sqaVar);
                    int i = js0Var.h.J;
                    sqaVar.b0 = S < i;
                    int i2 = S % i;
                    sqaVar.W = i2 == 0;
                    sqaVar.a0 = i2 == i - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
            default:
                if (!(view instanceof sqa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    sqa sqaVar2 = (sqa) view;
                    js0Var.r.getClass();
                    int S2 = RecyclerView.S(sqaVar2);
                    int i3 = js0Var.s.J;
                    sqaVar2.b0 = S2 < i3;
                    int i4 = S2 % i3;
                    sqaVar2.W = i4 == 0;
                    sqaVar2.a0 = i4 == i3 - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
        }
    }
}
