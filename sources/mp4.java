// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mp4 extends ImageButton {
    public final /* synthetic */ rp4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp4(rp4 rp4Var, Context context) {
        super(context);
        this.a = rp4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
