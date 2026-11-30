// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r59 extends pl4 {
    public final /* synthetic */ w59 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r59(w59 w59Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.V = w59Var;
    }

    @Override // pl4
    public final int getAdditionalHeight() {
        u47 u47Var;
        w59 w59Var = this.V;
        if (w59Var.I.isEmpty() || (u47Var = w59Var.K) == null) {
            return 0;
        }
        return gl.M(8.0f) + u47Var.getMeasuredHeight();
    }
}
