// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class v14 extends u14 {
    public final /* synthetic */ w14 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v14(w14 w14Var, Context context, int i) {
        super(w14Var.s, context, i);
        this.P = w14Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
