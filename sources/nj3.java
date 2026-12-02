// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class nj3 extends uh3 {
    public final /* synthetic */ yk3 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nj3(yk3 yk3Var, Context context, yk3 yk3Var2, int i, int i2) {
        super(context, yk3Var2, i, i2);
        this.P0 = yk3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.P0).actionBar;
        return !aVar.C() && super.dispatchTouchEvent(motionEvent);
    }
}
