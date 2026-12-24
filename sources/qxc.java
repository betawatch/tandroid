// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qxc extends oz4 {
    public final n7 O;
    public final /* synthetic */ rxc P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qxc(rxc rxcVar, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.P = rxcVar;
        n7 n7Var = this.r;
        this.O = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(xo6.M0(2131742781, null));
        n7Var.addTextChangedListener(new os6(this, (byte) 25));
        n7Var.setOnEditorActionListener(new rsc(this, (byte) 1));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.P.A0(motionEvent, this.O);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
