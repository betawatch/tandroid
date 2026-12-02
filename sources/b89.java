// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
