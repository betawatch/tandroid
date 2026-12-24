// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class el9 extends pt4 {
    public final /* synthetic */ jl9 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el9(jl9 jl9Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.b0 = jl9Var;
    }

    @Override // pt4
    public final int getAdditionalHeight() {
        bh7 bh7Var;
        jl9 jl9Var = this.b0;
        if (jl9Var.L.isEmpty() || (bh7Var = jl9Var.N) == null) {
            return 0;
        }
        return cn.M(8.0f) + bh7Var.getMeasuredHeight();
    }
}
