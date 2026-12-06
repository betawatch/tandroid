// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ae8 extends a {
    public final /* synthetic */ ge8 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae8(ge8 ge8Var, Activity activity) {
        super(activity, null);
        this.I1 = ge8Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        this.I1.b.invalidate();
    }
}
