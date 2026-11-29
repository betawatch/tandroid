// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class r9b extends x88 {
    public final /* synthetic */ s9b V3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9b(s9b s9bVar, Context context, lfb lfbVar, v88 v88Var, f73 f73Var) {
        super(context, lfbVar, v88Var, f73Var);
        this.V3 = s9bVar;
    }

    @Override // x88
    public final boolean C0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.V3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate() {
        if (mk5.c) {
            mk5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (mk5.c) {
            mk5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
