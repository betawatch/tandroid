// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ql3 extends zj3 {
    public final /* synthetic */ zm3 S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql3(zm3 zm3Var, Context context, zm3 zm3Var2, int i, int i2) {
        super(context, zm3Var2, i, i2);
        this.S0 = zm3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.S0).actionBar;
        return !aVar.D() && super.dispatchTouchEvent(motionEvent);
    }
}
