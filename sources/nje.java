// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nje extends by3 {
    public final /* synthetic */ pje l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nje(pje pjeVar, Context context) {
        super(context);
        this.l2 = pjeVar;
    }

    @Override // sx3, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        n74 n74Var = this.l2.M;
        if (n74Var == null || n74Var.getVisibility() != 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // sx3, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.l2.m();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.l2.m();
    }
}
