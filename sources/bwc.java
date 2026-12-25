// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bwc extends vuc {
    public final z6c f0;
    public qr2 g0;
    public boolean h0;

    public bwc(Context context, z6c z6cVar) {
        super(6, 0, z6cVar, context, false, false);
        this.f0 = z6cVar;
        this.c.setTextSize(14);
        this.b.setTranslationY(-cn.O(0.33f));
        this.c.setTranslationY(-cn.O(0.67f));
    }

    @Override // vuc
    public final void i(int i) {
        qr2 qr2Var;
        super.i(i);
        if (!this.h0 || (qr2Var = this.g0) == null) {
            return;
        }
        this.a.setImageDrawable(qr2Var);
    }
}
