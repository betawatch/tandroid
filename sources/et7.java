// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class et7 extends wd4 {
    public final /* synthetic */ int F;
    public final /* synthetic */ ko0 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public et7(ko0 ko0Var, Context context, kt7 kt7Var, cyb cybVar, mi7 mi7Var, int i) {
        super(context, kt7Var, cybVar, mi7Var);
        this.G = ko0Var;
        this.F = i;
    }

    @Override // wd4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((pt7) this.G.c).X0(this.F) && super.onInterceptTouchEvent(motionEvent);
    }
}
