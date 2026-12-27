// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r54 extends q54 {
    public final /* synthetic */ s54 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r54(s54 s54Var, Context context, int i) {
        super(s54Var.s, context, i);
        this.S = s54Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.S.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
