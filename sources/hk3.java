// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class hk3 extends oi3 {
    public final /* synthetic */ sl3 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk3(sl3 sl3Var, Context context, sl3 sl3Var2, int i, int i2) {
        super(context, sl3Var2, i, i2);
        this.P0 = sl3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.P0).actionBar;
        return !aVar.B() && super.dispatchTouchEvent(motionEvent);
    }
}
