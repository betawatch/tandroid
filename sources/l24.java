// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l24 extends cg0 {
    public final /* synthetic */ o24 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l24(o24 o24Var, Context context) {
        super(context);
        this.K = o24Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (gp5.b(this)) {
            return;
        }
        super.invalidate();
        this.K.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (gp5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
