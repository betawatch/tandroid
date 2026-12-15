// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ud5 extends View {
    public final /* synthetic */ sf5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud5(sf5 sf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = sf5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
