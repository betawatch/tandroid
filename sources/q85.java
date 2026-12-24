// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class q85 extends meb {
    public final /* synthetic */ byte F3 = 0;
    public final /* synthetic */ k11 G3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q85(c95 c95Var, Context context, int i, long j, h8c h8cVar) {
        super(context, i, j, h8cVar, null);
        this.G3 = c95Var;
    }

    @Override // i01
    public final int J() {
        switch (this.F3) {
            case 1:
                return ((meb) this.G3).J();
            default:
                return super.J();
        }
    }

    @Override // meb, i01, vi0
    public final d61 j() {
        switch (this.F3) {
            case 0:
                c95 c95Var = (c95) this.G3;
                return new d61(c95Var.c, c95Var.K0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q85(meb mebVar, Context context, int i, long j, h8c h8cVar, View view) {
        super(context, i, j, h8cVar, view);
        this.G3 = mebVar;
    }
}
