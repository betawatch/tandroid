// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class t89 extends mn4 {
    public final /* synthetic */ y89 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t89(y89 y89Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.V = y89Var;
    }

    @Override // mn4
    public final int getAdditionalHeight() {
        p77 p77Var;
        y89 y89Var = this.V;
        if (y89Var.I.isEmpty() || (p77Var = y89Var.K) == null) {
            return 0;
        }
        return pl.M(8.0f) + p77Var.getMeasuredHeight();
    }
}
