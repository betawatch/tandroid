// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s54 extends yg0 {
    public final /* synthetic */ v54 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s54(v54 v54Var, Context context) {
        super(context);
        this.K = v54Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (yu5.b(this)) {
            return;
        }
        super.invalidate();
        this.K.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (yu5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
