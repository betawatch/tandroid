// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
