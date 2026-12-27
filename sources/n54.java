// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n54 extends vg0 {
    public final /* synthetic */ q54 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n54(q54 q54Var, Context context) {
        super(context);
        this.K = q54Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (ru5.b(this)) {
            return;
        }
        super.invalidate();
        this.K.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (ru5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
