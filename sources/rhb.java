// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class rhb extends rg6 {
    public final /* synthetic */ shb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rhb(shb shbVar, Context context, float f) {
        super(context, f);
        this.S = shbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
