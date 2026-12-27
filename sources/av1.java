// default package

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class av1 extends UndoView {
    public final /* synthetic */ byte n0 = 1;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av1(qx1 qx1Var, Activity activity, qx1 qx1Var2, bqd bqdVar) {
        super(activity, qx1Var2, true, bqdVar);
        this.o0 = qx1Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void b(CharacterStyle characterStyle) {
        switch (this.n0) {
            case 0:
                ((qx1) this.o0).t6(characterStyle, false, null, null);
                break;
        }
    }

    @Override // org.telegram.ui.Components.UndoView, android.view.View
    public final void invalidate() {
        switch (this.n0) {
            case 1:
                super.invalidate();
                ((ij5) this.o0).invalidate();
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
                xt1 xt1Var = ((qx1) this.o0).q2;
                setAdditionalTranslationY((xt1Var == null || !(((i2 = xt1Var.a0) == 1 || i2 == 3) && xt1Var.W)) ? 0.0f : an.M(xt1Var.getStyleHeight()));
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
            default:
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av1(ij5 ij5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.o0 = ij5Var;
    }
}
