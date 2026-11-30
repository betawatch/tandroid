// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class qab extends t98 {
    public final /* synthetic */ rab V3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qab(rab rabVar, Context context, jgb jgbVar, r98 r98Var, j63 j63Var) {
        super(context, jgbVar, r98Var, j63Var);
        this.V3 = rabVar;
    }

    @Override // t98
    public final boolean C0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.V3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate() {
        if (vk5.c) {
            vk5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (vk5.c) {
            vk5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
