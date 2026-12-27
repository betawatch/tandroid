// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class eqb extends fn8 {
    public final /* synthetic */ fqb J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqb(fqb fqbVar, Context context, ewb ewbVar, dn8 dn8Var, ua3 ua3Var) {
        super(context, ewbVar, dn8Var, ua3Var);
        this.J3 = fqbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (uu5.c) {
            uu5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // fn8
    public final boolean w0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.J3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (uu5.c) {
            uu5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
