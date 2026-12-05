// default package

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mt1 extends UndoView {
    public final /* synthetic */ byte k0 = 0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt1(bw1 bw1Var, Activity activity, bw1 bw1Var2, hvb hvbVar) {
        super(activity, bw1Var2, true, hvbVar);
        this.l0 = bw1Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void b(CharacterStyle characterStyle) {
        switch (this.k0) {
            case 0:
                ((bw1) this.l0).m6(characterStyle, false, null, null);
                break;
        }
    }

    @Override // org.telegram.ui.Components.UndoView, android.view.View
    public final void invalidate() {
        switch (this.k0) {
            case 1:
                super.invalidate();
                ((ib5) this.l0).invalidate();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        int i2;
        switch (this.k0) {
            case 0:
                hs1 hs1Var = ((bw1) this.l0).m2;
                setAdditionalTranslationY((hs1Var == null || !(((i2 = hs1Var.U) == 1 || i2 == 3) && hs1Var.T)) ? 0.0f : pl.M(hs1Var.getStyleHeight()));
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
            default:
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt1(ib5 ib5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.l0 = ib5Var;
    }
}
