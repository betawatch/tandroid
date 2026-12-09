// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class mkc extends bu4 {
    public final n7 L;
    public final /* synthetic */ nkc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mkc(nkc nkcVar, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.M = nkcVar;
        n7 n7Var = this.r;
        this.L = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(kh6.M0(2131742924, null));
        n7Var.addTextChangedListener(new sl6(this, (byte) 24));
        n7Var.setOnEditorActionListener(new t6(this, (byte) 28));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
