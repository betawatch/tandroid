// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jxc extends ewc {
    public final h8c f0;
    public sr2 g0;
    public boolean h0;

    public jxc(Context context, h8c h8cVar) {
        super(6, 0, h8cVar, context, false, false);
        this.f0 = h8cVar;
        this.c.setTextSize(14);
        this.b.setTranslationY(-cn.O(0.33f));
        this.c.setTranslationY(-cn.O(0.67f));
    }

    @Override // ewc
    public final void i(int i) {
        sr2 sr2Var;
        super.i(i);
        if (!this.h0 || (sr2Var = this.g0) == null) {
            return;
        }
        this.a.setImageDrawable(sr2Var);
    }
}
