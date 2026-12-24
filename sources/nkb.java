// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class nkb extends md6 {
    public final /* synthetic */ pkb u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nkb(pkb pkbVar, Context context, float f) {
        super(context, f);
        this.u0 = pkbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
