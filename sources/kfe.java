// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kfe extends hz4 {
    public final n7 O;
    public final /* synthetic */ lfe P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kfe(lfe lfeVar, Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.P = lfeVar;
        n7 n7Var = this.r;
        this.O = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(oo6.M0(2131742784, null));
        n7Var.addTextChangedListener(new gs6(this, (byte) 26));
        n7Var.setOnEditorActionListener(new jae(this, (byte) 1));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.P.A0(motionEvent, this.O);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
