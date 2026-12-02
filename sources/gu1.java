// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class gu1 extends br0 {
    public final /* synthetic */ ku1 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu1(ku1 ku1Var, Context context, int i, stb stbVar) {
        super(i, stbVar, context);
        this.M = ku1Var;
    }

    @Override // br0
    public final int getSideMenuWidth() {
        bw1 bw1Var = this.M.R;
        int i = bw1.Ed;
        return bw1Var.n7();
    }
}
