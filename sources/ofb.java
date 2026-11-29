// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ofb extends kf6 {
    public final /* synthetic */ pfb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ofb(pfb pfbVar, Context context, float f) {
        super(context, f);
        this.S = pfbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
