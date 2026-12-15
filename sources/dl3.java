// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dl3 extends lj3 {
    public final /* synthetic */ om3 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl3(om3 om3Var, Context context, om3 om3Var2, int i, int i2) {
        super(context, om3Var2, i, i2);
        this.P0 = om3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.P0).actionBar;
        return !aVar.C() && super.dispatchTouchEvent(motionEvent);
    }
}
