// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class i24 extends k44 {
    public final /* synthetic */ w44 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i24(w44 w44Var, Context context) {
        super(w44Var, context, 0);
        this.I = w44Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.y0.invalidate();
        }
    }
}
