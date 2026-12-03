// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
