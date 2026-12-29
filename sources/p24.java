// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p24 extends o24 {
    public final /* synthetic */ q24 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p24(q24 q24Var, Context context, int i) {
        super(q24Var.s, context, i);
        this.S = q24Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.S.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
