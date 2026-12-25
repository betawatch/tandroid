// default package

import android.app.Activity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class m18 extends tnc {
    public final /* synthetic */ n18 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m18(n18 n18Var, Activity activity, z6c z6cVar) {
        super(activity, z6cVar);
        this.x = n18Var;
    }

    @Override // tnc, w6c
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(d7c.u0(d7c.F6, this.x.getResourceProvider()));
    }
}
