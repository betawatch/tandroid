// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class bma extends zc9 {
    public final /* synthetic */ vla a;

    public bma(vla vlaVar) {
        this.a = vlaVar;
    }

    @Override // zc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        if (!(view instanceof yoa)) {
            rect.left = 0;
            rect.top = 0;
            rect.bottom = 0;
            rect.right = 0;
            return;
        }
        yoa yoaVar = (yoa) view;
        vla vlaVar = this.a;
        vlaVar.n.getClass();
        int S = RecyclerView.S(yoaVar);
        int i = vlaVar.r.J;
        yoaVar.b0 = S < i;
        int i2 = S % i;
        yoaVar.W = i2 == 0;
        yoaVar.a0 = i2 == i - 1;
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 0;
        rect.right = 0;
    }
}
