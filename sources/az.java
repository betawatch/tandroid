// default package

import android.os.Build;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class az extends pcd {
    public final /* synthetic */ hz g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az(hz hzVar, ez ezVar) {
        super(ezVar);
        this.g = hzVar;
    }

    @Override // pcd
    public final void b(cdd cddVar) {
        if ((cddVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.b(cddVar);
    }

    @Override // pcd
    public final void c(cdd cddVar) {
        hz hzVar = this.g;
        yy yyVar = hzVar.V;
        ez ezVar = hzVar.b;
        if (Build.VERSION.SDK_INT < 30 || (cddVar.a.c() & 8) == 0) {
            return;
        }
        hzVar.U = true;
        ezVar.removeCallbacks(yyVar);
        ezVar.postDelayed(yyVar, 150L);
    }

    @Override // pcd
    public final hza e(cdd cddVar, hza hzaVar) {
        if ((cddVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.e(cddVar, hzaVar);
        return hzaVar;
    }
}
