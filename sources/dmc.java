// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dmc extends ou4 {
    public final n7 L;
    public final /* synthetic */ emc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmc(emc emcVar, Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.M = emcVar;
        n7 n7Var = this.r;
        this.L = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(hi6.M0(2131742893, null));
        n7Var.addTextChangedListener(new pm6(this, (byte) 24));
        n7Var.setOnEditorActionListener(new cmc(this, (byte) 0));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
