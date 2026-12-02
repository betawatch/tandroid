// default package

import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
