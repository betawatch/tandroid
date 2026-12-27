// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pge extends jfe {
    public final krd f0;
    public kr2 g0;
    public boolean h0;

    public pge(Context context, krd krdVar) {
        super(6, 0, krdVar, context, false, false);
        this.f0 = krdVar;
        this.c.setTextSize(14);
        this.b.setTranslationY(-an.O(0.33f));
        this.c.setTranslationY(-an.O(0.67f));
    }

    @Override // jfe
    public final void i(int i) {
        kr2 kr2Var;
        super.i(i);
        if (!this.h0 || (kr2Var = this.g0) == null) {
            return;
        }
        this.a.setImageDrawable(kr2Var);
    }
}
