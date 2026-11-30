// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ueb extends tj5 {
    public final /* synthetic */ cfb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ueb(cfb cfbVar, Context context) {
        super(context);
        this.a = cfbVar;
    }

    @Override // tj5, android.view.View
    public final void invalidate() {
        super.invalidate();
        c30 c30Var = this.a.G0;
        if (c30Var != null) {
            c30Var.m();
        }
    }
}
