// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class v05 extends q0b {
    public final /* synthetic */ byte u3 = 0;
    public final /* synthetic */ lz0 v3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v05(h15 h15Var, Context context, int i, long j, stb stbVar) {
        super(context, i, j, stbVar, null);
        this.v3 = h15Var;
    }

    @Override // ky0
    public final int K() {
        switch (this.u3) {
            case 1:
                return ((q0b) this.v3).K();
            default:
                return super.K();
        }
    }

    @Override // q0b, ky0, xg0
    public final b41 j() {
        switch (this.u3) {
            case 0:
                h15 h15Var = (h15) this.v3;
                return new b41(h15Var.c, h15Var.H0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v05(q0b q0bVar, Context context, int i, long j, stb stbVar, View view) {
        super(context, i, j, stbVar, view);
        this.v3 = q0bVar;
    }
}
