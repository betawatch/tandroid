// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class apc extends wnc {
    public final k0c c0;
    public jp2 d0;
    public boolean e0;

    public apc(Context context, k0c k0cVar) {
        super(6, 0, k0cVar, context, false, false);
        this.c0 = k0cVar;
        this.c.setTextSize(14);
        this.b.setTranslationY(-bm.O(0.33f));
        this.c.setTranslationY(-bm.O(0.67f));
    }

    @Override // wnc
    public final void i(int i) {
        jp2 jp2Var;
        super.i(i);
        if (!this.e0 || (jp2Var = this.d0) == null) {
            return;
        }
        this.a.setImageDrawable(jp2Var);
    }
}
