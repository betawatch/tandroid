// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bja extends x99 {
    public final /* synthetic */ uia a;
    public final /* synthetic */ sla b;

    public bja(sla slaVar, uia uiaVar) {
        this.b = slaVar;
        this.a = uiaVar;
    }

    @Override // x99
    public final void d(Rect rect, View view, RecyclerView recyclerView, ka9 ka9Var) {
        uia uiaVar = this.a;
        if (uiaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            via viaVar = uiaVar.x;
            viaVar.z1();
            if (S <= viaVar.U) {
                rect.top = 0;
            } else {
                rect.top = gl.M(2.0f);
            }
            rect.right = uiaVar.x.C1(S) ? 0 : gl.M(2.0f);
            return;
        }
        if (!(view instanceof vla)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        vla vlaVar = (vla) view;
        uiaVar.h.getClass();
        int S2 = RecyclerView.S(vlaVar);
        int i = uiaVar.x.J;
        vlaVar.b0 = S2 < i;
        int i2 = S2 % i;
        vlaVar.W = i2 == 0;
        vlaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
