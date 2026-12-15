// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class cl3 extends kj3 {
    public final /* synthetic */ nm3 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl3(nm3 nm3Var, Context context, nm3 nm3Var2, int i, int i2) {
        super(context, nm3Var2, i, i2);
        this.P0 = nm3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.P0).actionBar;
        return !aVar.C() && super.dispatchTouchEvent(motionEvent);
    }
}
