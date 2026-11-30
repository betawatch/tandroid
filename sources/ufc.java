// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ufc extends tr4 {
    public final l7 L;
    public final /* synthetic */ vfc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ufc(vfc vfcVar, Context context, trb trbVar) {
        super(context, trbVar);
        this.M = vfcVar;
        l7 l7Var = this.r;
        this.L = l7Var;
        l7Var.setImeOptions(268435459);
        l7Var.setHint(xd6.M0(2131742983, null));
        l7Var.addTextChangedListener(new xj6(this, (byte) 22));
        l7Var.setOnEditorActionListener(new j(this, (byte) 28));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.F0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
