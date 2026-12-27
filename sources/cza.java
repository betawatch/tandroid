// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cza extends zo9 {
    public final /* synthetic */ yya a;
    public final /* synthetic */ s1b b;

    public cza(s1b s1bVar, yya yyaVar) {
        this.b = s1bVar;
        this.a = yyaVar;
    }

    @Override // zo9
    public final void d(Rect rect, View view, RecyclerView recyclerView, mp9 mp9Var) {
        yya yyaVar = this.a;
        if (yyaVar.h.getAdapter() == this.b.H) {
            int U = RecyclerView.U(view);
            rect.left = 0;
            rect.bottom = 0;
            zya zyaVar = yyaVar.s;
            zyaVar.z1();
            if (U <= zyaVar.U) {
                rect.top = 0;
            } else {
                rect.top = an.M(2.0f);
            }
            rect.right = yyaVar.s.C1(U) ? 0 : an.M(2.0f);
            return;
        }
        if (view instanceof v1b) {
            yyaVar.f((v1b) view);
            int i = s1b.r0(yyaVar) ? yyaVar.N.b : 0;
            rect.set(0, 0, i, i);
        } else {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
        }
    }
}
