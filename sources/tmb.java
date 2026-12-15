// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class tmb extends fk6 {
    public final /* synthetic */ umb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tmb(umb umbVar, Context context, float f) {
        super(context, f);
        this.S = umbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
