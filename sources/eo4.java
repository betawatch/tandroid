// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class eo4 extends ImageButton {
    public final /* synthetic */ jo4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo4(jo4 jo4Var, Context context) {
        super(context);
        this.a = jo4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
