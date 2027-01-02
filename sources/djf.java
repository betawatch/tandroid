// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class djf extends br4 {
    public final n7 O;
    public final /* synthetic */ ejf P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public djf(ejf ejfVar, Context context, ave aveVar) {
        super(context, aveVar);
        this.P = ejfVar;
        n7 n7Var = this.r;
        this.O = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(md6.M0(2131742685, null));
        n7Var.addTextChangedListener(new qcb(this, (byte) 6));
        n7Var.setOnEditorActionListener(new kef(this, (byte) 1));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.P.A0(motionEvent, this.O);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
