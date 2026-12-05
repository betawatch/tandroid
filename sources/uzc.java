// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uzc extends wn3 {
    public final /* synthetic */ vzc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uzc(vzc vzcVar, Context context) {
        super(context);
        this.M = vzcVar;
    }

    @Override // wn3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.M.y && super.onTouchEvent(motionEvent);
    }
}
