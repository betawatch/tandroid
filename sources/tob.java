// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class tob extends tk6 {
    public final /* synthetic */ uob S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tob(uob uobVar, Context context, float f) {
        super(context, f);
        this.S = uobVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
