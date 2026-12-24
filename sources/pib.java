// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class pib extends vg8 {
    public final /* synthetic */ qib G3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pib(qib qibVar, Context context, qob qobVar, tg8 tg8Var, n83 n83Var) {
        super(context, qobVar, tg8Var, n83Var);
        this.G3 = qibVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (pp5.c) {
            pp5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // vg8
    public final boolean w0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.G3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (pp5.c) {
            pp5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
