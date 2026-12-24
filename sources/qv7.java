// default package

import android.app.Activity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qv7 extends vgc {
    public final /* synthetic */ rv7 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv7(rv7 rv7Var, Activity activity, k0c k0cVar) {
        super(activity, k0cVar);
        this.x = rv7Var;
    }

    @Override // vgc, h0c
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(p0c.u0(p0c.F6, this.x.getResourceProvider()));
    }
}
