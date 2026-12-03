// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ocb extends nb8 {
    public final /* synthetic */ pcb Z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ocb(pcb pcbVar, Context context, gib gibVar, lb8 lb8Var, w73 w73Var) {
        super(context, gibVar, lb8Var, w73Var);
        this.Z3 = pcbVar;
    }

    @Override // nb8
    public final boolean E0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.Z3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate() {
        if (mm5.c) {
            mm5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (mm5.c) {
            mm5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
