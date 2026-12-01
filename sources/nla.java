// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nla extends hc9 {
    public final /* synthetic */ gla a;
    public final /* synthetic */ eoa b;

    public nla(eoa eoaVar, gla glaVar) {
        this.b = eoaVar;
        this.a = glaVar;
    }

    @Override // hc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, vc9 vc9Var) {
        gla glaVar = this.a;
        if (glaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            hla hlaVar = glaVar.x;
            hlaVar.z1();
            if (S <= hlaVar.U) {
                rect.top = 0;
            } else {
                rect.top = gl.M(2.0f);
            }
            rect.right = glaVar.x.C1(S) ? 0 : gl.M(2.0f);
            return;
        }
        if (!(view instanceof ioa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        ioa ioaVar = (ioa) view;
        glaVar.h.getClass();
        int S2 = RecyclerView.S(ioaVar);
        int i = glaVar.x.J;
        ioaVar.b0 = S2 < i;
        int i2 = S2 % i;
        ioaVar.W = i2 == 0;
        ioaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
