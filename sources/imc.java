// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class imc extends pu4 {
    public final n7 L;
    public final /* synthetic */ jmc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public imc(jmc jmcVar, Context context, cyb cybVar) {
        super(context, cybVar);
        this.M = jmcVar;
        n7 n7Var = this.r;
        this.L = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(ki6.M0(2131742893, null));
        n7Var.addTextChangedListener(new sm6(this, (byte) 24));
        n7Var.setOnEditorActionListener(new hmc(this, (byte) 0));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
