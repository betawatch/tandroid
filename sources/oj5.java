// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oj5 extends View {
    public final /* synthetic */ nl5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj5(nl5 nl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = nl5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.E0();
        }
    }
}
