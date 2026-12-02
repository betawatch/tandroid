// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
