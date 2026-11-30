// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class n95 extends View {
    public final /* synthetic */ lb5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n95(lb5 lb5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = lb5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.J0();
        }
    }
}
