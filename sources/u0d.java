// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class u0d extends fo3 {
    public final /* synthetic */ v0d M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0d(v0d v0dVar, Context context) {
        super(context);
        this.M = v0dVar;
    }

    @Override // fo3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.M.y && super.onTouchEvent(motionEvent);
    }
}
