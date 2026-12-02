// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class t89 extends ln4 {
    public final /* synthetic */ y89 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t89(y89 y89Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.V = y89Var;
    }

    @Override // ln4
    public final int getAdditionalHeight() {
        o77 o77Var;
        y89 y89Var = this.V;
        if (y89Var.I.isEmpty() || (o77Var = y89Var.K) == null) {
            return 0;
        }
        return ol.M(8.0f) + o77Var.getMeasuredHeight();
    }
}
