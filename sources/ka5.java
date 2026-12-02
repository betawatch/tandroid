// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ka5 extends View {
    public final /* synthetic */ jc5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka5(jc5 jc5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.a = jc5Var;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.a.D0();
        }
    }
}
