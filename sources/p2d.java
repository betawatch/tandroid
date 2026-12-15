// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class p2d extends ro3 {
    public final /* synthetic */ q2d M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2d(q2d q2dVar, Context context) {
        super(context);
        this.M = q2dVar;
    }

    @Override // ro3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.M.y && super.onTouchEvent(motionEvent);
    }
}
