// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class d04 extends c04 {
    public final /* synthetic */ e04 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d04(e04 e04Var, Context context, int i) {
        super(e04Var.s, context, i);
        this.P = e04Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
