// default package

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bv1 extends UndoView {
    public final /* synthetic */ byte n0 = 1;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv1(rx1 rx1Var, Activity activity, rx1 rx1Var2, krd krdVar) {
        super(activity, rx1Var2, true, krdVar);
        this.o0 = rx1Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void b(CharacterStyle characterStyle) {
        switch (this.n0) {
            case 0:
                ((rx1) this.o0).t6(characterStyle, false, null, null);
                break;
        }
    }

    @Override // org.telegram.ui.Components.UndoView, android.view.View
    public final void invalidate() {
        switch (this.n0) {
            case 1:
                super.invalidate();
                ((kj5) this.o0).invalidate();
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        int i2;
        switch (this.n0) {
            case 0:
                yt1 yt1Var = ((rx1) this.o0).q2;
                setAdditionalTranslationY((yt1Var == null || !(((i2 = yt1Var.a0) == 1 || i2 == 3) && yt1Var.W)) ? 0.0f : an.M(yt1Var.getStyleHeight()));
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
            default:
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv1(kj5 kj5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.o0 = kj5Var;
    }
}
