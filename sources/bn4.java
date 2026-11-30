// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bn4 extends ImageButton {
    public final /* synthetic */ gn4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn4(gn4 gn4Var, Context context) {
        super(context);
        this.a = gn4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
