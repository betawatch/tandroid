// default package

import android.app.Activity;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ej2 extends LinearLayout {
    public final /* synthetic */ hj2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej2(hj2 hj2Var, Activity activity) {
        super(activity);
        this.a = hj2Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.E0();
    }
}
