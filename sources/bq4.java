// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bq4 extends ImageButton {
    public final /* synthetic */ gq4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq4(gq4 gq4Var, Context context) {
        super(context);
        this.a = gq4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
