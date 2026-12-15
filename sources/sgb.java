// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class sgb extends ef8 {
    public final /* synthetic */ tgb G3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sgb(tgb tgbVar, Context context, nmb nmbVar, cf8 cf8Var, s83 s83Var) {
        super(context, nmbVar, cf8Var, s83Var);
        this.G3 = tgbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (bp5.c) {
            bp5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // ef8
    public final boolean w0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.G3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (bp5.c) {
            bp5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
