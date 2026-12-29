// default package

import android.app.Activity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hd0 extends pd0 {
    public final /* synthetic */ gd0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd0(qd0 qd0Var, Activity activity, gd0 gd0Var) {
        super(qd0Var, activity);
        this.T = gd0Var;
    }

    @Override // pd0, android.view.View
    public final void invalidate() {
        super.invalidate();
        this.T.invalidate();
    }
}
