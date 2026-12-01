// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gxc extends en3 {
    public final /* synthetic */ ixc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gxc(ixc ixcVar, Context context) {
        super(context);
        this.M = ixcVar;
    }

    @Override // en3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.M.y && super.onTouchEvent(motionEvent);
    }
}
