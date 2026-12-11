// default package

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class st1 extends UndoView {
    public final /* synthetic */ byte k0 = 0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st1(hw1 hw1Var, Activity activity, hw1 hw1Var2, ewb ewbVar) {
        super(activity, hw1Var2, true, ewbVar);
        this.l0 = hw1Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void b(CharacterStyle characterStyle) {
        switch (this.k0) {
            case 0:
                ((hw1) this.l0).n6(characterStyle, false, null, null);
                break;
        }
    }

    @Override // org.telegram.ui.Components.UndoView, android.view.View
    public final void invalidate() {
        switch (this.k0) {
            case 1:
                super.invalidate();
                ((tc5) this.l0).invalidate();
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
                qs1 qs1Var = ((hw1) this.l0).m2;
                setAdditionalTranslationY((qs1Var == null || !(((i2 = qs1Var.U) == 1 || i2 == 3) && qs1Var.T)) ? 0.0f : am.M(qs1Var.getStyleHeight()));
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
            default:
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st1(tc5 tc5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.l0 = tc5Var;
    }
}
