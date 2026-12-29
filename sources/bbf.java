// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bbf extends jv4 {
    public final l7 O;
    public final /* synthetic */ cbf P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bbf(cbf cbfVar, Context context, ule uleVar) {
        super(context, uleVar);
        this.P = cbfVar;
        l7 l7Var = this.r;
        this.O = l7Var;
        l7Var.setImeOptions(268435459);
        l7Var.setHint(fj6.M0(2131742749, null));
        byte b = 1;
        l7Var.addTextChangedListener(new w5f(this, b));
        l7Var.setOnEditorActionListener(new g6f(this, b));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.P.A0(motionEvent, this.O);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
