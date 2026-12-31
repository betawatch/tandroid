// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.ImageButton;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class lo4 extends ImageButton {
    public final /* synthetic */ qo4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo4(qo4 qo4Var, Context context) {
        super(context);
        this.a = qo4Var;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.a.N) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
