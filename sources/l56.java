// default package

import android.content.Context;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class l56 extends LimitPreviewView {
    public final /* synthetic */ m56 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l56(m56 m56Var, Context context, int i, int i2, int i3, float f, kqb kqbVar) {
        super(context, i, i2, i3, f, kqbVar);
        this.q0 = m56Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.q0.e.a2) {
            return;
        }
        super.invalidate();
    }
}
