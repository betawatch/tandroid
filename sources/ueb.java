// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ueb extends bf8 {
    public final /* synthetic */ veb J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ueb(veb vebVar, Context context, qkb qkbVar, ze8 ze8Var, x73 x73Var) {
        super(context, qkbVar, ze8Var, x73Var);
        this.J3 = vebVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (fp5.c) {
            fp5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // bf8
    public final boolean w0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.J3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (fp5.c) {
            fp5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
