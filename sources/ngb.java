// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ngb extends tg8 {
    public final /* synthetic */ ogb J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ngb(ogb ogbVar, Context context, lmb lmbVar, rg8 rg8Var, y73 y73Var) {
        super(context, lmbVar, rg8Var, y73Var);
        this.J3 = ogbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (hp5.c) {
            hp5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // tg8
    public final boolean w0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.J3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (hp5.c) {
            hp5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
