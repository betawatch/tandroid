// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dkc extends zt4 {
    public final n7 L;
    public final /* synthetic */ ekc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dkc(ekc ekcVar, Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.M = ekcVar;
        n7 n7Var = this.r;
        this.L = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(jh6.M0(2131742910, null));
        n7Var.addTextChangedListener(new rl6(this, (byte) 24));
        n7Var.setOnEditorActionListener(new ckc(this, (byte) 0));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
