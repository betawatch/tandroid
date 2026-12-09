// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ifb extends ie8 {
    public final /* synthetic */ jfb F3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ifb(jfb jfbVar, Context context, zkb zkbVar, ge8 ge8Var, g83 g83Var) {
        super(context, zkbVar, ge8Var, g83Var);
        this.F3 = jfbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (fo5.c) {
            fo5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // ie8
    public final boolean w0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.F3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (fo5.c) {
            fo5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
