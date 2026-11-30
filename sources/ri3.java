// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ri3 extends yg3 {
    public final /* synthetic */ dk3 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri3(dk3 dk3Var, Context context, dk3 dk3Var2, int i, int i2) {
        super(context, dk3Var2, i, i2);
        this.P0 = dk3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.P0).actionBar;
        return !aVar.z() && super.dispatchTouchEvent(motionEvent);
    }
}
