// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ibb extends s96 {
    public final /* synthetic */ kbb x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ibb(kbb kbbVar, Context context, float f) {
        super(context, f);
        this.x0 = kbbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.x0.d.invalidate();
        super.invalidate();
    }
}
