// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p76 extends xp8 {
    public final /* synthetic */ z76 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p76(z76 z76Var, Context context, wue wueVar) {
        super(wueVar, context, true);
        this.a0 = z76Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.a0.Z1) {
            return;
        }
        super.invalidate();
    }
}
