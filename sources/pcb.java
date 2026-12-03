// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class pcb extends ob8 {
    public final /* synthetic */ qcb Z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pcb(qcb qcbVar, Context context, hib hibVar, mb8 mb8Var, x73 x73Var) {
        super(context, hibVar, mb8Var, x73Var);
        this.Z3 = qcbVar;
    }

    @Override // ob8
    public final boolean E0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.Z3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate() {
        if (om5.c) {
            om5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (om5.c) {
            om5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
