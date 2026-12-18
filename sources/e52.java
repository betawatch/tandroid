// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e52 extends vg6 {
    public final /* synthetic */ f52 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e52(f52 f52Var, Context context) {
        super(context);
        this.r = f52Var;
    }

    @Override // vg6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        q52 q52Var = (q52) this.r.V;
        return le9.g(8.0f, q52Var.O.getPaddingTop() - q52Var.d.W.c, k);
    }

    @Override // vg6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
