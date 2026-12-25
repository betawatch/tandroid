// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class mpb extends jm8 {
    public final /* synthetic */ npb J3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mpb(npb npbVar, Context context, nvb nvbVar, hm8 hm8Var, ab3 ab3Var) {
        super(context, nvbVar, hm8Var, ab3Var);
        this.J3 = npbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (zu5.c) {
            zu5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // jm8
    public final boolean w0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.J3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (zu5.c) {
            zu5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
