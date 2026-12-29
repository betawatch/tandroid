// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rl3 extends ak3 {
    public final /* synthetic */ an3 S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rl3(an3 an3Var, Context context, an3 an3Var2, int i, int i2) {
        super(context, an3Var2, i, i2);
        this.S0 = an3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.S0).actionBar;
        return !aVar.D() && super.dispatchTouchEvent(motionEvent);
    }
}
