// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class hz3 extends gz3 {
    public final /* synthetic */ iz3 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz3(iz3 iz3Var, Context context, int i) {
        super(iz3Var.s, context, i);
        this.P = iz3Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
