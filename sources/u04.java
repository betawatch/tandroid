// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class u04 extends af0 {
    public final /* synthetic */ x04 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u04(x04 x04Var, Context context) {
        super(context);
        this.H = x04Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (mm5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (mm5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
