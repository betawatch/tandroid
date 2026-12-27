// default package

import android.app.Activity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h18 extends t6e {
    public final /* synthetic */ i18 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h18(i18 i18Var, Activity activity, bqd bqdVar) {
        super(activity, bqdVar);
        this.x = i18Var;
    }

    @Override // t6e, ypd
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(fqd.u0(fqd.F6, this.x.getResourceProvider()));
    }
}
