// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bt7 extends vd4 {
    public final /* synthetic */ int F;
    public final /* synthetic */ ko0 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt7(ko0 ko0Var, Context context, ht7 ht7Var, yxb yxbVar, ji7 ji7Var, int i) {
        super(context, ht7Var, yxbVar, ji7Var);
        this.G = ko0Var;
        this.F = i;
    }

    @Override // vd4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((mt7) this.G.c).X0(this.F) && super.onInterceptTouchEvent(motionEvent);
    }
}
