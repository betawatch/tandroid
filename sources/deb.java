// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class deb extends ga6 {
    public final /* synthetic */ feb u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public deb(feb febVar, Context context, float f) {
        super(context, f);
        this.u0 = febVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
