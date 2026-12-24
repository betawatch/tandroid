// default package

import android.app.Activity;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class gl2 extends LinearLayout {
    public final /* synthetic */ jl2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl2(jl2 jl2Var, Activity activity) {
        super(activity);
        this.a = jl2Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.z0();
    }
}
