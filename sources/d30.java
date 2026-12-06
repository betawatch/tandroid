// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class d30 extends x5a {
    public final /* synthetic */ l30 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d30(l30 l30Var, Activity activity, nvb nvbVar) {
        super(nvbVar, activity, false);
        this.n0 = l30Var;
    }

    @Override // x5a
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}
