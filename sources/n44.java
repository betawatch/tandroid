// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class n44 extends xf0 {
    public final /* synthetic */ q44 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n44(q44 q44Var, Context context) {
        super(context);
        this.K = q44Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (vt5.b(this)) {
            return;
        }
        super.invalidate();
        this.K.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (vt5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
