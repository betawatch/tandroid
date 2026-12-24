// default package

import android.app.Activity;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mn2 extends LinearLayout {
    public final /* synthetic */ pn2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mn2(pn2 pn2Var, Activity activity) {
        super(activity);
        this.a = pn2Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.z0();
    }
}
