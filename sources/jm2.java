// default package

import android.app.Activity;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jm2 extends LinearLayout {
    public final /* synthetic */ mm2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm2(mm2 mm2Var, Activity activity) {
        super(activity);
        this.a = mm2Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.x0();
    }
}
