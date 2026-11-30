// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gn4 extends ImageButton {
    public final /* synthetic */ ln4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn4(ln4 ln4Var, Context context) {
        super(context);
        this.a = ln4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
