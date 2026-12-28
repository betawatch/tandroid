// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class j7f extends iv4 {
    public final l7 O;
    public final /* synthetic */ k7f P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7f(k7f k7fVar, Context context, wie wieVar) {
        super(context, wieVar);
        this.P = k7fVar;
        l7 l7Var = this.r;
        this.O = l7Var;
        l7Var.setImeOptions(268435459);
        l7Var.setHint(ki6.M0(2131742784, null));
        byte b = 1;
        l7Var.addTextChangedListener(new e2f(this, b));
        l7Var.setOnEditorActionListener(new o2f(this, b));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.P.A0(motionEvent, this.O);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
