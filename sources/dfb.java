// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class dfb extends zd8 {
    public final /* synthetic */ efb F3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dfb(efb efbVar, Context context, ukb ukbVar, xd8 xd8Var, e83 e83Var) {
        super(context, ukbVar, xd8Var, e83Var);
        this.F3 = efbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (eo5.c) {
            eo5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // zd8
    public final boolean w0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.F3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (eo5.c) {
            eo5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
