// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ke9 extends po4 {
    public final /* synthetic */ pe9 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke9(pe9 pe9Var, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.V = pe9Var;
    }

    @Override // po4
    public final int getAdditionalHeight() {
        ab7 ab7Var;
        pe9 pe9Var = this.V;
        if (pe9Var.I.isEmpty() || (ab7Var = pe9Var.K) == null) {
            return 0;
        }
        return bm.M(8.0f) + ab7Var.getMeasuredHeight();
    }
}
