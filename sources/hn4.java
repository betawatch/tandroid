// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hn4 extends ImageButton {
    public final /* synthetic */ mn4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn4(mn4 mn4Var, Context context) {
        super(context);
        this.a = mn4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
