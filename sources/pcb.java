// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class pcb extends ob8 {
    public final /* synthetic */ qcb Z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pcb(qcb qcbVar, Context context, hib hibVar, mb8 mb8Var, w73 w73Var) {
        super(context, hibVar, mb8Var, w73Var);
        this.Z3 = qcbVar;
    }

    @Override // ob8
    public final boolean E0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.Z3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate() {
        if (nm5.c) {
            nm5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (nm5.c) {
            nm5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
