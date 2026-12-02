// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class do4 extends ImageButton {
    public final /* synthetic */ io4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public do4(io4 io4Var, Context context) {
        super(context);
        this.a = io4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
