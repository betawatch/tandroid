// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
