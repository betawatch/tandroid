// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class b89 extends rm4 {
    public final /* synthetic */ g89 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b89(g89 g89Var, Context context, atb atbVar) {
        super(context, atbVar);
        this.V = g89Var;
    }

    @Override // rm4
    public final int getAdditionalHeight() {
        u67 u67Var;
        g89 g89Var = this.V;
        if (g89Var.I.isEmpty() || (u67Var = g89Var.K) == null) {
            return 0;
        }
        return gl.M(8.0f) + u67Var.getMeasuredHeight();
    }
}
