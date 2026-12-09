// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class op4 extends ImageButton {
    public final /* synthetic */ tp4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op4(tp4 tp4Var, Context context) {
        super(context);
        this.a = tp4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
