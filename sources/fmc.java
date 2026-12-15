// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fmc extends pu4 {
    public final n7 L;
    public final /* synthetic */ gmc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fmc(gmc gmcVar, Context context, ayb aybVar) {
        super(context, aybVar);
        this.M = gmcVar;
        n7 n7Var = this.r;
        this.L = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(ii6.M0(2131742893, null));
        n7Var.addTextChangedListener(new qm6(this, (byte) 24));
        n7Var.setOnEditorActionListener(new emc(this, (byte) 0));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
