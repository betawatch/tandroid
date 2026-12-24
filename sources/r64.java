// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class r64 extends d94 {
    public final /* synthetic */ p94 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r64(p94 p94Var, Context context) {
        super(p94Var, context, 1);
        this.L = p94Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.L.N.invalidate();
        }
    }
}
