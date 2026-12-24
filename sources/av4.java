// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class av4 extends ImageButton {
    public final /* synthetic */ fv4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av4(fv4 fv4Var, Context context) {
        super(context);
        this.a = fv4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
