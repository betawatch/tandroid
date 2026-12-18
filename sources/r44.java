// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class r44 extends q44 {
    public final /* synthetic */ s44 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r44(s44 s44Var, Context context, int i) {
        super(s44Var.s, context, i);
        this.S = s44Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.S.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
