// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cq4 extends ImageButton {
    public final /* synthetic */ hq4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq4(hq4 hq4Var, Context context) {
        super(context);
        this.a = hq4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
