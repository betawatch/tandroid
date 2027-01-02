// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fz3 extends ez3 {
    public final /* synthetic */ gz3 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz3(gz3 gz3Var, Context context, int i) {
        super(gz3Var.s, context, i);
        this.S = gz3Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.S.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
