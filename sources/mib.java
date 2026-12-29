// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mib extends gd6 {
    public final /* synthetic */ oib x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mib(oib oibVar, Context context, float f) {
        super(context, f);
        this.x0 = oibVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.x0.d.invalidate();
        super.invalidate();
    }
}
