// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class r04 extends wf0 {
    public final /* synthetic */ u04 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r04(u04 u04Var, Context context) {
        super(context);
        this.K = u04Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (cm5.b(this)) {
            return;
        }
        super.invalidate();
        this.K.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (cm5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
