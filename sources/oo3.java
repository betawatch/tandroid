// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class oo3 extends xm3 {
    public final /* synthetic */ zp3 S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo3(zp3 zp3Var, Context context, zp3 zp3Var2, int i, int i2) {
        super(context, zp3Var2, i, i2);
        this.S0 = zp3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.S0).actionBar;
        return !aVar.D() && super.dispatchTouchEvent(motionEvent);
    }
}
