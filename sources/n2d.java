// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class n2d extends ro3 {
    public final /* synthetic */ o2d M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2d(o2d o2dVar, Context context) {
        super(context);
        this.M = o2dVar;
    }

    @Override // ro3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.M.y && super.onTouchEvent(motionEvent);
    }
}
