// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class dyc extends xn3 {
    public final /* synthetic */ fyc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dyc(fyc fycVar, Context context) {
        super(context);
        this.M = fycVar;
    }

    @Override // xn3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.M.y && super.onTouchEvent(motionEvent);
    }
}
