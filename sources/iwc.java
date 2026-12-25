// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class iwc extends mz4 {
    public final n7 O;
    public final /* synthetic */ jwc P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iwc(jwc jwcVar, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.P = jwcVar;
        n7 n7Var = this.r;
        this.O = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(uo6.M0(2131742784, null));
        n7Var.addTextChangedListener(new ms6(this, (byte) 25));
        n7Var.setOnEditorActionListener(new irc(this, (byte) 1));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.P.A0(motionEvent, this.O);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
