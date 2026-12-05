// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gp4 extends ImageButton {
    public final /* synthetic */ lp4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp4(lp4 lp4Var, Context context) {
        super(context);
        this.a = lp4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
