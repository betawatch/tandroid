// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ub5 extends View {
    public final /* synthetic */ td5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub5(td5 td5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = td5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
