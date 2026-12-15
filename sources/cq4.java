// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cq4 extends ImageButton {
    public final /* synthetic */ hq4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq4(hq4 hq4Var, Context context) {
        super(context);
        this.a = hq4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
