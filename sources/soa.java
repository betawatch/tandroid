// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class soa extends uf9 {
    public final /* synthetic */ ooa a;
    public final /* synthetic */ uqa b;

    public soa(uqa uqaVar, ooa ooaVar) {
        this.b = uqaVar;
        this.a = ooaVar;
    }

    @Override // uf9
    public final void d(Rect rect, View view, RecyclerView recyclerView, hg9 hg9Var) {
        ooa ooaVar = this.a;
        if (ooaVar.h.getAdapter() == this.b.H) {
            int U = RecyclerView.U(view);
            rect.left = 0;
            rect.bottom = 0;
            poa poaVar = ooaVar.s;
            poaVar.z1();
            if (U <= poaVar.U) {
                rect.top = 0;
            } else {
                rect.top = nm.M(2.0f);
            }
            rect.right = ooaVar.s.C1(U) ? 0 : nm.M(2.0f);
            return;
        }
        if (view instanceof xqa) {
            ooaVar.f((xqa) view);
            int i = uqa.s0(ooaVar) ? ooaVar.N.b : 0;
            rect.set(0, 0, i, i);
        } else {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
        }
    }
}
