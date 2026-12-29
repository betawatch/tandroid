// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lqa extends mh9 {
    public final /* synthetic */ hqa a;
    public final /* synthetic */ nsa b;

    public lqa(nsa nsaVar, hqa hqaVar) {
        this.b = nsaVar;
        this.a = hqaVar;
    }

    @Override // mh9
    public final void d(Rect rect, View view, RecyclerView recyclerView, zh9 zh9Var) {
        hqa hqaVar = this.a;
        if (hqaVar.h.getAdapter() == this.b.H) {
            int U = RecyclerView.U(view);
            rect.left = 0;
            rect.bottom = 0;
            iqa iqaVar = hqaVar.s;
            iqaVar.z1();
            if (U <= iqaVar.U) {
                rect.top = 0;
            } else {
                rect.top = nm.M(2.0f);
            }
            rect.right = hqaVar.s.C1(U) ? 0 : nm.M(2.0f);
            return;
        }
        if (view instanceof qsa) {
            hqaVar.f((qsa) view);
            int i = nsa.s0(hqaVar) ? hqaVar.N.b : 0;
            rect.set(0, 0, i, i);
        } else {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
        }
    }
}
