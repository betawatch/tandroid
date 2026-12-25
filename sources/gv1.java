// default package

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gv1 extends UndoView {
    public final /* synthetic */ byte n0 = 1;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv1(wx1 wx1Var, Activity activity, wx1 wx1Var2, z6c z6cVar) {
        super(activity, wx1Var2, true, z6cVar);
        this.o0 = wx1Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void b(CharacterStyle characterStyle) {
        switch (this.n0) {
            case 0:
                ((wx1) this.o0).s6(characterStyle, false, null, null);
                break;
        }
    }

    @Override // org.telegram.ui.Components.UndoView, android.view.View
    public final void invalidate() {
        switch (this.n0) {
            case 1:
                super.invalidate();
                ((pj5) this.o0).invalidate();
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
                du1 du1Var = ((wx1) this.o0).q2;
                setAdditionalTranslationY((du1Var == null || !(((i2 = du1Var.a0) == 1 || i2 == 3) && du1Var.W)) ? 0.0f : cn.M(du1Var.getStyleHeight()));
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
            default:
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv1(pj5 pj5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.o0 = pj5Var;
    }
}
