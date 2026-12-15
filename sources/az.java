// default package

import android.os.Build;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class az extends ccd {
    public final /* synthetic */ hz g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az(hz hzVar, ez ezVar) {
        super(ezVar);
        this.g = hzVar;
    }

    @Override // ccd
    public final void b(pcd pcdVar) {
        if ((pcdVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.b(pcdVar);
    }

    @Override // ccd
    public final void c(pcd pcdVar) {
        hz hzVar = this.g;
        yy yyVar = hzVar.V;
        ez ezVar = hzVar.b;
        if (Build.VERSION.SDK_INT < 30 || (pcdVar.a.c() & 8) == 0) {
            return;
        }
        hzVar.U = true;
        ezVar.removeCallbacks(yyVar);
        ezVar.postDelayed(yyVar, 150L);
    }

    @Override // ccd
    public final jgc e(pcd pcdVar, jgc jgcVar) {
        if ((pcdVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.e(pcdVar, jgcVar);
        return jgcVar;
    }
}
