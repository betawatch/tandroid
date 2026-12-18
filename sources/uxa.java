// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uxa extends mn9 {
    public final /* synthetic */ qxa a;
    public final /* synthetic */ m0b b;

    public uxa(m0b m0bVar, qxa qxaVar) {
        this.b = m0bVar;
        this.a = qxaVar;
    }

    @Override // mn9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zn9 zn9Var) {
        qxa qxaVar = this.a;
        if (qxaVar.h.getAdapter() == this.b.H) {
            int U = RecyclerView.U(view);
            rect.left = 0;
            rect.bottom = 0;
            rxa rxaVar = qxaVar.s;
            rxaVar.z1();
            if (U <= rxaVar.U) {
                rect.top = 0;
            } else {
                rect.top = cm.M(2.0f);
            }
            rect.right = qxaVar.s.C1(U) ? 0 : cm.M(2.0f);
            return;
        }
        if (view instanceof p0b) {
            qxaVar.f((p0b) view);
            int i = m0b.q0(qxaVar) ? qxaVar.N.b : 0;
            rect.set(0, 0, i, i);
        } else {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
        }
    }
}
