// default package

import android.app.Activity;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class en2 extends LinearLayout {
    public final /* synthetic */ hn2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en2(hn2 hn2Var, Activity activity) {
        super(activity);
        this.a = hn2Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.z0();
    }
}
