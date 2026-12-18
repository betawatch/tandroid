// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class p54 extends w74 {
    public final /* synthetic */ i84 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p54(i84 i84Var, Context context) {
        super(i84Var, context, 2);
        this.L = i84Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.L.k0.invalidate();
        }
    }
}
