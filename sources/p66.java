// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p66 extends LimitPreviewView {
    public final /* synthetic */ q66 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p66(q66 q66Var, Context context, int i, int i2, int i3, float f, trb trbVar) {
        super(context, i, i2, i3, f, trbVar);
        this.q0 = q66Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.q0.e.a2) {
            return;
        }
        super.invalidate();
    }
}
