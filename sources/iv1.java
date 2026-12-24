// default package

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class iv1 extends UndoView {
    public final /* synthetic */ byte n0 = 1;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv1(yx1 yx1Var, Activity activity, yx1 yx1Var2, h8c h8cVar) {
        super(activity, yx1Var2, true, h8cVar);
        this.o0 = yx1Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void b(CharacterStyle characterStyle) {
        switch (this.n0) {
            case 0:
                ((yx1) this.o0).s6(characterStyle, false, null, null);
                break;
        }
    }

    @Override // org.telegram.ui.Components.UndoView, android.view.View
    public final void invalidate() {
        switch (this.n0) {
            case 1:
                super.invalidate();
                ((tj5) this.o0).invalidate();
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
                fu1 fu1Var = ((yx1) this.o0).q2;
                setAdditionalTranslationY((fu1Var == null || !(((i2 = fu1Var.a0) == 1 || i2 == 3) && fu1Var.W)) ? 0.0f : cn.M(fu1Var.getStyleHeight()));
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
            default:
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv1(tj5 tj5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.o0 = tj5Var;
    }
}
