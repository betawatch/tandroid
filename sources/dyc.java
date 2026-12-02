// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class dyc extends wn3 {
    public final /* synthetic */ fyc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dyc(fyc fycVar, Context context) {
        super(context);
        this.M = fycVar;
    }

    @Override // wn3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.M.y && super.onTouchEvent(motionEvent);
    }
}
