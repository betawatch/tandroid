// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class pgb extends bf8 {
    public final /* synthetic */ qgb G3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pgb(qgb qgbVar, Context context, gmb gmbVar, ze8 ze8Var, s83 s83Var) {
        super(context, gmbVar, ze8Var, s83Var);
        this.G3 = qgbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (zo5.c) {
            zo5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // bf8
    public final boolean w0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.G3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (zo5.c) {
            zo5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
