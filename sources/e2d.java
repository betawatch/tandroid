// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class e2d extends ro3 {
    public final /* synthetic */ f2d M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2d(f2d f2dVar, Context context) {
        super(context);
        this.M = f2dVar;
    }

    @Override // ro3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.M.y && super.onTouchEvent(motionEvent);
    }
}
