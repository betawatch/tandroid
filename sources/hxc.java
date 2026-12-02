// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class hxc extends dn3 {
    public final /* synthetic */ jxc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hxc(jxc jxcVar, Context context) {
        super(context);
        this.M = jxcVar;
    }

    @Override // dn3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.M.y && super.onTouchEvent(motionEvent);
    }
}
