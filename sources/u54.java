// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u54 extends yg0 {
    public final /* synthetic */ x54 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u54(x54 x54Var, Context context) {
        super(context);
        this.K = x54Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (cv5.b(this)) {
            return;
        }
        super.invalidate();
        this.K.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (cv5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
