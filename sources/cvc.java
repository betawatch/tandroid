// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cvc extends gn3 {
    public final /* synthetic */ evc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvc(evc evcVar, Context context) {
        super(context);
        this.M = evcVar;
    }

    @Override // gn3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.M.y && super.onTouchEvent(motionEvent);
    }
}
