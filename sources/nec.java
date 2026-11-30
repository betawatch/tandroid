// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nec extends or4 {
    public final l7 L;
    public final /* synthetic */ oec M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nec(oec oecVar, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.M = oecVar;
        l7 l7Var = this.r;
        this.L = l7Var;
        l7Var.setImeOptions(268435459);
        l7Var.setHint(sc6.M0(2131742983, null));
        l7Var.addTextChangedListener(new si6(this, (byte) 22));
        l7Var.setOnEditorActionListener(new j(this, (byte) 28));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.F0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
