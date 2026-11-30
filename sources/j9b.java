// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class j9b extends m88 {
    public final /* synthetic */ k9b P3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9b(k9b k9bVar, Context context, cfb cfbVar, k88 k88Var, g63 g63Var) {
        super(context, cfbVar, k88Var, g63Var);
        this.P3 = k9bVar;
    }

    @Override // m88
    public final boolean C0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.P3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate() {
        if (rj5.c) {
            rj5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (rj5.c) {
            rj5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
