// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class neb extends dd8 {
    public final /* synthetic */ oeb F3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public neb(oeb oebVar, Context context, dkb dkbVar, bd8 bd8Var, b83 b83Var) {
        super(context, dkbVar, bd8Var, b83Var);
        this.F3 = oebVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (bn5.c) {
            bn5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // dd8
    public final boolean w0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.F3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (bn5.c) {
            bn5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
