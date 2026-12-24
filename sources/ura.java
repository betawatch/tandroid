// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ura extends mi9 {
    public final /* synthetic */ qra a;
    public final /* synthetic */ kua b;

    public ura(kua kuaVar, qra qraVar) {
        this.b = kuaVar;
        this.a = qraVar;
    }

    @Override // mi9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zi9 zi9Var) {
        qra qraVar = this.a;
        if (qraVar.h.getAdapter() == this.b.E) {
            int U = RecyclerView.U(view);
            rect.left = 0;
            rect.bottom = 0;
            rra rraVar = qraVar.s;
            rraVar.z1();
            if (U <= rraVar.U) {
                rect.top = 0;
            } else {
                rect.top = bm.M(2.0f);
            }
            rect.right = qraVar.s.C1(U) ? 0 : bm.M(2.0f);
            return;
        }
        if (view instanceof nua) {
            qraVar.f((nua) view);
            int i = kua.r0(qraVar) ? qraVar.K.b : 0;
            rect.set(0, 0, i, i);
        } else {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
        }
    }
}
