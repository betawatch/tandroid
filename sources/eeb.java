// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class eeb extends wc8 {
    public final /* synthetic */ feb Z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eeb(feb febVar, Context context, ujb ujbVar, uc8 uc8Var, w73 w73Var) {
        super(context, ujbVar, uc8Var, w73Var);
        this.Z3 = febVar;
    }

    @Override // wc8
    public final boolean E0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.Z3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate() {
        if (vm5.c) {
            vm5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (vm5.c) {
            vm5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
