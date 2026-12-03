// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gk3 extends ni3 {
    public final /* synthetic */ rl3 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk3(rl3 rl3Var, Context context, rl3 rl3Var2, int i, int i2) {
        super(context, rl3Var2, i, i2);
        this.P0 = rl3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.P0).actionBar;
        return !aVar.B() && super.dispatchTouchEvent(motionEvent);
    }
}
