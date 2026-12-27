// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class uu4 extends ImageButton {
    public final /* synthetic */ zu4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu4(zu4 zu4Var, Context context) {
        super(context);
        this.a = zu4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
