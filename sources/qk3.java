// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qk3 extends zi3 {
    public final /* synthetic */ bm3 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk3(bm3 bm3Var, Context context, bm3 bm3Var2, int i, int i2) {
        super(context, bm3Var2, i, i2);
        this.P0 = bm3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.P0).actionBar;
        return !aVar.C() && super.dispatchTouchEvent(motionEvent);
    }
}
