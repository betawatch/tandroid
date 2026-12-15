// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class is0 extends pg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ps0 b;

    public /* synthetic */ is0(ps0 ps0Var, byte b) {
        this.a = b;
        this.b = ps0Var;
    }

    @Override // pg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ch9 ch9Var) {
        byte b = this.a;
        ps0 ps0Var = this.b;
        switch (b) {
            case 0:
                if (!(view instanceof usa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    usa usaVar = (usa) view;
                    ps0Var.f.getClass();
                    int T = RecyclerView.T(usaVar);
                    int i = ps0Var.h.J;
                    usaVar.b0 = T < i;
                    int i2 = T % i;
                    usaVar.W = i2 == 0;
                    usaVar.a0 = i2 == i - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
            default:
                if (!(view instanceof usa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    usa usaVar2 = (usa) view;
                    ps0Var.r.getClass();
                    int T2 = RecyclerView.T(usaVar2);
                    int i3 = ps0Var.s.J;
                    usaVar2.b0 = T2 < i3;
                    int i4 = T2 % i3;
                    usaVar2.W = i4 == 0;
                    usaVar2.a0 = i4 == i3 - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
        }
    }
}
