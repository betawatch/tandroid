// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class no3 extends wm3 {
    public final /* synthetic */ yp3 S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no3(yp3 yp3Var, Context context, yp3 yp3Var2, int i, int i2) {
        super(context, yp3Var2, i, i2);
        this.S0 = yp3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.S0).actionBar;
        return !aVar.D() && super.dispatchTouchEvent(motionEvent);
    }
}
