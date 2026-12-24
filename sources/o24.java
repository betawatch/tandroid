// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class o24 extends b54 {
    public final /* synthetic */ n54 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o24(n54 n54Var, Context context) {
        super(n54Var, context, 1);
        this.I = n54Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.K.invalidate();
        }
    }
}
