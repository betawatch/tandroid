// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fxe extends ds3 {
    public final /* synthetic */ gxe P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fxe(gxe gxeVar, Context context) {
        super(context);
        this.P = gxeVar;
    }

    @Override // ds3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.P.y && super.onTouchEvent(motionEvent);
    }
}
