// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d14 extends c14 {
    public final /* synthetic */ e14 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d14(e14 e14Var, Context context, int i) {
        super(e14Var.s, context, i);
        this.P = e14Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
