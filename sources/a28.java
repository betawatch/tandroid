// default package

import android.app.Activity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class a28 extends apc {
    public final /* synthetic */ b28 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a28(b28 b28Var, Activity activity, h8c h8cVar) {
        super(activity, h8cVar);
        this.x = b28Var;
    }

    @Override // apc, e8c
    public final void updateColors() {
        super.updateColors();
        this.c.setTextColor(l8c.u0(l8c.F6, this.x.getResourceProvider()));
    }
}
