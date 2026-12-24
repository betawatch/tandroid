// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class o35 extends o6b {
    public final /* synthetic */ byte C3 = 0;
    public final /* synthetic */ sz0 D3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o35(a45 a45Var, Context context, int i, long j, k0c k0cVar) {
        super(context, i, j, k0cVar, null);
        this.D3 = a45Var;
    }

    @Override // ry0
    public final int J() {
        switch (this.C3) {
            case 1:
                return ((o6b) this.D3).J();
            default:
                return super.J();
        }
    }

    @Override // o6b, ry0, jh0
    public final j41 j() {
        switch (this.C3) {
            case 0:
                a45 a45Var = (a45) this.D3;
                return new j41(a45Var.c, a45Var.H0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o35(o6b o6bVar, Context context, int i, long j, k0c k0cVar, View view) {
        super(context, i, j, k0cVar, view);
        this.D3 = o6bVar;
    }
}
