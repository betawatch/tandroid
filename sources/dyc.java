// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class dyc extends xn3 {
    public final /* synthetic */ fyc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dyc(fyc fycVar, Context context) {
        super(context);
        this.M = fycVar;
    }

    @Override // xn3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.M.y && super.onTouchEvent(motionEvent);
    }
}
