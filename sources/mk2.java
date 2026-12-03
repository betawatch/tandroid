// default package

import android.app.Activity;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class mk2 extends LinearLayout {
    public final /* synthetic */ pk2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk2(pk2 pk2Var, Activity activity) {
        super(activity);
        this.a = pk2Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }
}
