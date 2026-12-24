// default package

import android.os.Build;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class az extends yfd {
    public final /* synthetic */ hz g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az(hz hzVar, ez ezVar) {
        super(ezVar);
        this.g = hzVar;
    }

    @Override // yfd
    public final void b(mgd mgdVar) {
        if ((mgdVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.b(mgdVar);
    }

    @Override // yfd
    public final void c(mgd mgdVar) {
        hz hzVar = this.g;
        yy yyVar = hzVar.V;
        ez ezVar = hzVar.b;
        if (Build.VERSION.SDK_INT < 30 || (mgdVar.a.c() & 8) == 0) {
            return;
        }
        hzVar.U = true;
        ezVar.removeCallbacks(yyVar);
        ezVar.postDelayed(yyVar, 150L);
    }

    @Override // yfd
    public final awb e(mgd mgdVar, awb awbVar) {
        if ((mgdVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.e(mgdVar, awbVar);
        return awbVar;
    }
}
