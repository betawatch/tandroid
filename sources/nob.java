// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class nob extends xl8 {
    public final /* synthetic */ oob J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nob(oob oobVar, Context context, kub kubVar, vl8 vl8Var, y93 y93Var) {
        super(context, kubVar, vl8Var, y93Var);
        this.J3 = oobVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (wt5.c) {
            wt5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // xl8
    public final boolean w0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.J3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (wt5.c) {
            wt5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
