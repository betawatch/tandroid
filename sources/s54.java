// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class s54 extends r54 {
    public final /* synthetic */ t54 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s54(t54 t54Var, Context context, int i) {
        super(t54Var.s, context, i);
        this.S = t54Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.S.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
