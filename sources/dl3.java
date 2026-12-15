// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
