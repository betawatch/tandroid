// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pk3 extends yi3 {
    public final /* synthetic */ am3 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pk3(am3 am3Var, Context context, am3 am3Var2, int i, int i2) {
        super(context, am3Var2, i, i2);
        this.P0 = am3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.P0).actionBar;
        return !aVar.C() && super.dispatchTouchEvent(motionEvent);
    }
}
