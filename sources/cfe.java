// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cfe extends xde {
    public final bqd f0;
    public jr2 g0;
    public boolean h0;

    public cfe(Context context, bqd bqdVar) {
        super(6, 0, bqdVar, context, false, false);
        this.f0 = bqdVar;
        this.c.setTextSize(14);
        this.b.setTranslationY(-an.O(0.33f));
        this.c.setTranslationY(-an.O(0.67f));
    }

    @Override // xde
    public final void i(int i) {
        jr2 jr2Var;
        super.i(i);
        if (!this.h0 || (jr2Var = this.g0) == null) {
            return;
        }
        this.a.setImageDrawable(jr2Var);
    }
}
