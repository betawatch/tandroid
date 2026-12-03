// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class v04 extends bf0 {
    public final /* synthetic */ y04 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v04(y04 y04Var, Context context) {
        super(context);
        this.H = y04Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (nm5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (nm5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
