// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class o54 extends vg0 {
    public final /* synthetic */ r54 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o54(r54 r54Var, Context context) {
        super(context);
        this.K = r54Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (tu5.b(this)) {
            return;
        }
        super.invalidate();
        this.K.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (tu5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
