// default package

import android.app.Activity;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dn2 extends LinearLayout {
    public final /* synthetic */ gn2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dn2(gn2 gn2Var, Activity activity) {
        super(activity);
        this.a = gn2Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.z0();
    }
}
