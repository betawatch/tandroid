// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class l0d extends eo3 {
    public final /* synthetic */ m0d M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0d(m0d m0dVar, Context context) {
        super(context);
        this.M = m0dVar;
    }

    @Override // eo3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.M.y && super.onTouchEvent(motionEvent);
    }
}
