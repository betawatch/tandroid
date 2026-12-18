// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qn3 extends zl3 {
    public final /* synthetic */ bp3 S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn3(bp3 bp3Var, Context context, bp3 bp3Var2, int i, int i2) {
        super(context, bp3Var2, i, i2);
        this.S0 = bp3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.S0).actionBar;
        return !aVar.B() && super.dispatchTouchEvent(motionEvent);
    }
}
