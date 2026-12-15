// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class is0 extends rg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ps0 b;

    public /* synthetic */ is0(ps0 ps0Var, byte b) {
        this.a = b;
        this.b = ps0Var;
    }

    @Override // rg9
    public final void d(Rect rect, View view, RecyclerView recyclerView, eh9 eh9Var) {
        byte b = this.a;
        ps0 ps0Var = this.b;
        switch (b) {
            case 0:
                if (!(view instanceof wsa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    wsa wsaVar = (wsa) view;
                    ps0Var.f.getClass();
                    int T = RecyclerView.T(wsaVar);
                    int i = ps0Var.h.J;
                    wsaVar.b0 = T < i;
                    int i2 = T % i;
                    wsaVar.W = i2 == 0;
                    wsaVar.a0 = i2 == i - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
            default:
                if (!(view instanceof wsa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    wsa wsaVar2 = (wsa) view;
                    ps0Var.r.getClass();
                    int T2 = RecyclerView.T(wsaVar2);
                    int i3 = ps0Var.s.J;
                    wsaVar2.b0 = T2 < i3;
                    int i4 = T2 % i3;
                    wsaVar2.W = i4 == 0;
                    wsaVar2.a0 = i4 == i3 - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
        }
    }
}
