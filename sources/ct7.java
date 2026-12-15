// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ct7 extends wd4 {
    public final /* synthetic */ int F;
    public final /* synthetic */ ko0 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct7(ko0 ko0Var, Context context, it7 it7Var, ayb aybVar, ki7 ki7Var, int i) {
        super(context, it7Var, aybVar, ki7Var);
        this.G = ko0Var;
        this.F = i;
    }

    @Override // wd4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((nt7) this.G.c).X0(this.F) && super.onInterceptTouchEvent(motionEvent);
    }
}
