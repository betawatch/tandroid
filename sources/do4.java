// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
