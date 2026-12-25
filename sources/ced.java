// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ced extends is3 {
    public final /* synthetic */ ded P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ced(ded dedVar, Context context) {
        super(context);
        this.P = dedVar;
    }

    @Override // is3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.P.y && super.onTouchEvent(motionEvent);
    }
}
