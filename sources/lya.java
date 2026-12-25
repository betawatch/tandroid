// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lya extends fo9 {
    public final /* synthetic */ hya a;
    public final /* synthetic */ a1b b;

    public lya(a1b a1bVar, hya hyaVar) {
        this.b = a1bVar;
        this.a = hyaVar;
    }

    @Override // fo9
    public final void d(Rect rect, View view, RecyclerView recyclerView, so9 so9Var) {
        hya hyaVar = this.a;
        if (hyaVar.h.getAdapter() == this.b.H) {
            int U = RecyclerView.U(view);
            rect.left = 0;
            rect.bottom = 0;
            iya iyaVar = hyaVar.s;
            iyaVar.z1();
            if (U <= iyaVar.U) {
                rect.top = 0;
            } else {
                rect.top = cn.M(2.0f);
            }
            rect.right = hyaVar.s.C1(U) ? 0 : cn.M(2.0f);
            return;
        }
        if (view instanceof d1b) {
            hyaVar.f((d1b) view);
            int i = a1b.r0(hyaVar) ? hyaVar.N.b : 0;
            rect.set(0, 0, i, i);
        } else {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
        }
    }
}
