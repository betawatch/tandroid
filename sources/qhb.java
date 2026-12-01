// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class qhb extends sg6 {
    public final /* synthetic */ rhb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qhb(rhb rhbVar, Context context, float f) {
        super(context, f);
        this.S = rhbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
