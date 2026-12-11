// default package

import android.app.Activity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kt7 extends ccc {
    public final /* synthetic */ lt7 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt7(lt7 lt7Var, Activity activity, ewb ewbVar) {
        super(activity, ewbVar);
        this.x = lt7Var;
    }

    @Override // ccc, bwb
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(jwb.w0(jwb.L6, this.x.getResourceProvider()));
    }
}
