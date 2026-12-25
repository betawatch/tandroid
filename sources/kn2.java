// default package

import android.app.Activity;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kn2 extends LinearLayout {
    public final /* synthetic */ nn2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn2(nn2 nn2Var, Activity activity) {
        super(activity);
        this.a = nn2Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.z0();
    }
}
