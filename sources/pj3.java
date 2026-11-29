// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pj3 extends yh3 {
    public final /* synthetic */ bl3 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj3(bl3 bl3Var, Context context, bl3 bl3Var2, int i, int i2) {
        super(context, bl3Var2, i, i2);
        this.P0 = bl3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.P0).actionBar;
        return !aVar.z() && super.dispatchTouchEvent(motionEvent);
    }
}
