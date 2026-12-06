// default package

import android.app.Activity;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qk2 extends LinearLayout {
    public final /* synthetic */ tk2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk2(tk2 tk2Var, Activity activity) {
        super(activity);
        this.a = tk2Var;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }
}
