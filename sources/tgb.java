// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class tgb extends ff8 {
    public final /* synthetic */ ugb G3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tgb(ugb ugbVar, Context context, qmb qmbVar, df8 df8Var, s83 s83Var) {
        super(context, qmbVar, df8Var, s83Var);
        this.G3 = ugbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (cp5.c) {
            cp5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // ff8
    public final boolean w0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.G3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (cp5.c) {
            cp5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
