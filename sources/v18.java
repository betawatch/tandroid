// default package

import android.app.Activity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v18 extends f8e {
    public final /* synthetic */ w18 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v18(w18 w18Var, Activity activity, krd krdVar) {
        super(activity, krdVar);
        this.x = w18Var;
    }

    @Override // f8e, hrd
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(ord.u0(ord.F6, this.x.getResourceProvider()));
    }
}
