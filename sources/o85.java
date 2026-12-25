// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class o85 extends ndb {
    public final /* synthetic */ byte F3 = 0;
    public final /* synthetic */ j11 G3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o85(b95 b95Var, Context context, int i, long j, z6c z6cVar) {
        super(context, i, j, z6cVar, null);
        this.G3 = b95Var;
    }

    @Override // h01
    public final int J() {
        switch (this.F3) {
            case 1:
                return ((ndb) this.G3).J();
            default:
                return super.J();
        }
    }

    @Override // ndb, h01, vi0
    public final b61 j() {
        switch (this.F3) {
            case 0:
                b95 b95Var = (b95) this.G3;
                return new b61(b95Var.c, b95Var.K0);
            default:
                return super.j();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o85(ndb ndbVar, Context context, int i, long j, z6c z6cVar, View view) {
        super(context, i, j, z6cVar, view);
        this.G3 = ndbVar;
    }
}
