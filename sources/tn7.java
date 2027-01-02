// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tn7 extends ua4 {
    public final /* synthetic */ int I;
    public final /* synthetic */ qo0 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tn7(qo0 qo0Var, Context context, zn7 zn7Var, ave aveVar, ff7 ff7Var, int i) {
        super(context, zn7Var, aveVar, ff7Var);
        this.J = qo0Var;
        this.I = i;
    }

    @Override // ua4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((eo7) this.J.c).b1(this.I) && super.onInterceptTouchEvent(motionEvent);
    }
}
