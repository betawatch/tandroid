// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lza extends fp9 {
    public final /* synthetic */ hza a;
    public final /* synthetic */ a2b b;

    public lza(a2b a2bVar, hza hzaVar) {
        this.b = a2bVar;
        this.a = hzaVar;
    }

    @Override // fp9
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
        hza hzaVar = this.a;
        if (hzaVar.h.getAdapter() == this.b.H) {
            int U = RecyclerView.U(view);
            rect.left = 0;
            rect.bottom = 0;
            iza izaVar = hzaVar.s;
            izaVar.z1();
            if (U <= izaVar.U) {
                rect.top = 0;
            } else {
                rect.top = cn.M(2.0f);
            }
            rect.right = hzaVar.s.C1(U) ? 0 : cn.M(2.0f);
            return;
        }
        if (view instanceof d2b) {
            hzaVar.f((d2b) view);
            int i = a2b.r0(hzaVar) ? hzaVar.N.b : 0;
            rect.set(0, 0, i, i);
        } else {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
        }
    }
}
