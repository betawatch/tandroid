// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class rba extends qv8 {
    public final /* synthetic */ sba N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rba(sba sbaVar, Context context) {
        super(2, null, context);
        this.N = sbaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        sba sbaVar = this.N;
        if (sbaVar.getParent() instanceof View) {
            ((View) sbaVar.getParent()).invalidate();
        }
    }
}
