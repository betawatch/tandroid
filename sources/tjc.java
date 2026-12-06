// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tjc extends wt4 {
    public final n7 L;
    public final /* synthetic */ ujc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tjc(ujc ujcVar, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.M = ujcVar;
        n7 n7Var = this.r;
        this.L = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(fg6.M0(2131742933, null));
        n7Var.addTextChangedListener(new fm6(this, (byte) 22));
        n7Var.setOnEditorActionListener(new t6(this, (byte) 27));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
