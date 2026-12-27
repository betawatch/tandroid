// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class uye extends es3 {
    public final /* synthetic */ vye P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uye(vye vyeVar, Context context) {
        super(context);
        this.P = vyeVar;
    }

    @Override // es3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.P.y && super.onTouchEvent(motionEvent);
    }
}
