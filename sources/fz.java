// default package

import android.os.Build;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fz extends and {
    public final /* synthetic */ mz g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz(mz mzVar, jz jzVar) {
        super(jzVar);
        this.g = mzVar;
    }

    @Override // and
    public final void b(nnd nndVar) {
        if ((nndVar.a.c() & 8) != 0) {
            mz mzVar = this.g;
            mzVar.X = false;
            mzVar.b.removeCallbacks(mzVar.Y);
        }
        super.b(nndVar);
    }

    @Override // and
    public final void c(nnd nndVar) {
        mz mzVar = this.g;
        dz dzVar = mzVar.Y;
        jz jzVar = mzVar.b;
        if (Build.VERSION.SDK_INT < 30 || (nndVar.a.c() & 8) == 0) {
            return;
        }
        mzVar.X = true;
        jzVar.removeCallbacks(dzVar);
        jzVar.postDelayed(dzVar, 150L);
    }

    @Override // and
    public final hsa e(nnd nndVar, hsa hsaVar) {
        if ((nndVar.a.c() & 8) != 0) {
            mz mzVar = this.g;
            mzVar.X = false;
            mzVar.b.removeCallbacks(mzVar.Y);
        }
        super.e(nndVar, hsaVar);
        return hsaVar;
    }
}
