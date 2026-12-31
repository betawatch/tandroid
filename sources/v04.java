// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v04 extends u04 {
    public final /* synthetic */ w04 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v04(w04 w04Var, Context context, int i) {
        super(w04Var.s, context, i);
        this.S = w04Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.S.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
