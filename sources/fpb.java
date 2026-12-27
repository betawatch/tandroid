// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fpb extends fm8 {
    public final /* synthetic */ gpb J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fpb(gpb gpbVar, Context context, gvb gvbVar, dm8 dm8Var, ta3 ta3Var) {
        super(context, gvbVar, dm8Var, ta3Var);
        this.J3 = gpbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (su5.c) {
            su5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // fm8
    public final boolean w0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.J3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (su5.c) {
            su5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
