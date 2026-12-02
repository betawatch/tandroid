// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class chc extends ps4 {
    public final l7 L;
    public final /* synthetic */ dhc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public chc(dhc dhcVar, Context context, atb atbVar) {
        super(context, atbVar);
        this.M = dhcVar;
        l7 l7Var = this.r;
        this.L = l7Var;
        l7Var.setImeOptions(268435459);
        l7Var.setHint(ue6.M0(2131742978, null));
        l7Var.addTextChangedListener(new uk6(this, (byte) 22));
        l7Var.setOnEditorActionListener(new j(this, (byte) 28));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
