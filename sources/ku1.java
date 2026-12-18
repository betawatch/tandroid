// default package

import android.app.Activity;
import android.text.style.CharacterStyle;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ku1 extends UndoView {
    public final /* synthetic */ byte n0 = 1;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku1(zw1 zw1Var, Activity activity, zw1 zw1Var2, f6c f6cVar) {
        super(activity, zw1Var2, true, f6cVar);
        this.o0 = zw1Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void b(CharacterStyle characterStyle) {
        switch (this.n0) {
            case 0:
                ((zw1) this.o0).s6(characterStyle, false, null, null);
                break;
        }
    }

    @Override // org.telegram.ui.Components.UndoView, android.view.View
    public final void invalidate() {
        switch (this.n0) {
            case 1:
                super.invalidate();
                ((mi5) this.o0).invalidate();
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
                it1 it1Var = ((zw1) this.o0).p2;
                setAdditionalTranslationY((it1Var == null || !(((i2 = it1Var.a0) == 1 || i2 == 3) && it1Var.W)) ? 0.0f : cm.M(it1Var.getStyleHeight()));
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
            default:
                super.k(j, i, obj, obj2, runnable, runnable2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku1(mi5 mi5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.o0 = mi5Var;
    }
}
