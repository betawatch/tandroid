// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class gk3 extends ni3 {
    public final /* synthetic */ rl3 P0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk3(rl3 rl3Var, Context context, rl3 rl3Var2, int i, int i2) {
        super(context, rl3Var2, i, i2);
        this.P0 = rl3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.P0).actionBar;
        return !aVar.B() && super.dispatchTouchEvent(motionEvent);
    }
}
