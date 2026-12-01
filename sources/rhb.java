// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
