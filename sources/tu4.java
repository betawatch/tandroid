// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tu4 extends ImageButton {
    public final /* synthetic */ yu4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu4(yu4 yu4Var, Context context) {
        super(context);
        this.a = yu4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
