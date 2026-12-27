// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dya extends ao9 {
    public final /* synthetic */ zxa a;
    public final /* synthetic */ t0b b;

    public dya(t0b t0bVar, zxa zxaVar) {
        this.b = t0bVar;
        this.a = zxaVar;
    }

    @Override // ao9
    public final void d(Rect rect, View view, RecyclerView recyclerView, no9 no9Var) {
        zxa zxaVar = this.a;
        if (zxaVar.h.getAdapter() == this.b.H) {
            int U = RecyclerView.U(view);
            rect.left = 0;
            rect.bottom = 0;
            aya ayaVar = zxaVar.s;
            ayaVar.z1();
            if (U <= ayaVar.U) {
                rect.top = 0;
            } else {
                rect.top = an.M(2.0f);
            }
            rect.right = zxaVar.s.C1(U) ? 0 : an.M(2.0f);
            return;
        }
        if (view instanceof w0b) {
            zxaVar.f((w0b) view);
            int i = t0b.r0(zxaVar) ? zxaVar.N.b : 0;
            rect.set(0, 0, i, i);
        } else {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
        }
    }
}
