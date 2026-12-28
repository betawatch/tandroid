// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gpf extends dp3 {
    public final /* synthetic */ hpf P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gpf(hpf hpfVar, Context context) {
        super(context);
        this.P = hpfVar;
    }

    @Override // dp3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.P.y && super.onTouchEvent(motionEvent);
    }
}
