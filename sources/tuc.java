// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tuc extends jm3 {
    public final /* synthetic */ uuc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tuc(uuc uucVar, Context context) {
        super(context);
        this.M = uucVar;
    }

    @Override // jm3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.M.y && super.onTouchEvent(motionEvent);
    }
}
