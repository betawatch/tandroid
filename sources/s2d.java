// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class s2d extends ro3 {
    public final /* synthetic */ t2d M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2d(t2d t2dVar, Context context) {
        super(context);
        this.M = t2dVar;
    }

    @Override // ro3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.M.y && super.onTouchEvent(motionEvent);
    }
}
