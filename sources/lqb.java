// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class lqb extends jn8 {
    public final /* synthetic */ mqb J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lqb(mqb mqbVar, Context context, lwb lwbVar, hn8 hn8Var, cb3 cb3Var) {
        super(context, lwbVar, hn8Var, cb3Var);
        this.J3 = mqbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (dv5.c) {
            dv5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // jn8
    public final boolean w0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.J3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (dv5.c) {
            dv5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
