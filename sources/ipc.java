// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ipc extends ou4 {
    public final n7 L;
    public final /* synthetic */ jpc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ipc(jpc jpcVar, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.M = jpcVar;
        n7 n7Var = this.r;
        this.L = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(wi6.M0(2131742812, null));
        n7Var.addTextChangedListener(new fn6(this, (byte) 24));
        n7Var.setOnEditorActionListener(new hpc(this, (byte) 0));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.A0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
