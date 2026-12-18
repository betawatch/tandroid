// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kj9 extends js4 {
    public final /* synthetic */ pj9 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj9(pj9 pj9Var, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.b0 = pj9Var;
    }

    @Override // js4
    public final int getAdditionalHeight() {
        of7 of7Var;
        pj9 pj9Var = this.b0;
        if (pj9Var.L.isEmpty() || (of7Var = pj9Var.N) == null) {
            return 0;
        }
        return cm.M(8.0f) + of7Var.getMeasuredHeight();
    }
}
