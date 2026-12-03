// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class cma extends zc9 {
    public final /* synthetic */ vla a;
    public final /* synthetic */ uoa b;

    public cma(uoa uoaVar, vla vlaVar) {
        this.b = uoaVar;
        this.a = vlaVar;
    }

    @Override // zc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        vla vlaVar = this.a;
        if (vlaVar.h.getAdapter() == this.b.R) {
            int S = RecyclerView.S(view);
            rect.left = 0;
            rect.bottom = 0;
            wla wlaVar = vlaVar.x;
            wlaVar.z1();
            if (S <= wlaVar.U) {
                rect.top = 0;
            } else {
                rect.top = ol.M(2.0f);
            }
            rect.right = vlaVar.x.C1(S) ? 0 : ol.M(2.0f);
            return;
        }
        if (!(view instanceof yoa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        yoa yoaVar = (yoa) view;
        vlaVar.h.getClass();
        int S2 = RecyclerView.S(yoaVar);
        int i = vlaVar.x.J;
        yoaVar.b0 = S2 < i;
        int i2 = S2 % i;
        yoaVar.W = i2 == 0;
        yoaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
