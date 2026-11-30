// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class aja extends x99 {
    public final /* synthetic */ uia a;

    public aja(uia uiaVar) {
        this.a = uiaVar;
    }

    @Override // x99
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        if (!(view instanceof vla)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        vla vlaVar = (vla) view;
        uia uiaVar = this.a;
        uiaVar.n.getClass();
        int S = RecyclerView.S(vlaVar);
        int i = uiaVar.r.J;
        vlaVar.b0 = S < i;
        int i2 = S % i;
        vlaVar.W = i2 == 0;
        vlaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
