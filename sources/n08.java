// default package

import android.app.Activity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class n08 extends wmc {
    public final /* synthetic */ o08 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n08(o08 o08Var, Activity activity, f6c f6cVar) {
        super(activity, f6cVar);
        this.x = o08Var;
    }

    @Override // wmc, c6c
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(j6c.u0(j6c.F6, this.x.getResourceProvider()));
    }
}
