// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ui3 extends bh3 {
    public final /* synthetic */ gk3 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui3(gk3 gk3Var, Context context, gk3 gk3Var2, int i, int i2) {
        super(context, gk3Var2, i, i2);
        this.P0 = gk3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.P0).actionBar;
        return !aVar.y() && super.dispatchTouchEvent(motionEvent);
    }
}
