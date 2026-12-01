// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
