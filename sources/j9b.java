// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class j9b extends xb8 {
    public final /* synthetic */ k9b J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9b(k9b k9bVar, Context context, efb efbVar, vb8 vb8Var, j63 j63Var) {
        super(context, efbVar, vb8Var, j63Var);
        this.J3 = k9bVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (dm5.c) {
            dm5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // xb8
    public final boolean w0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.J3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (dm5.c) {
            dm5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
