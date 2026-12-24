// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class nb6 extends LimitPreviewView {
    public final /* synthetic */ ob6 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb6(ob6 ob6Var, Context context, int i, int i2, int i3, float f, k0c k0cVar) {
        super(context, i, i2, i3, f, k0cVar);
        this.q0 = ob6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.q0.e.W1) {
            return;
        }
        super.invalidate();
    }
}
