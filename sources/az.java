// default package

import android.os.Build;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class az extends ncd {
    public final /* synthetic */ hz g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az(hz hzVar, ez ezVar) {
        super(ezVar);
        this.g = hzVar;
    }

    @Override // ncd
    public final void b(add addVar) {
        if ((addVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.b(addVar);
    }

    @Override // ncd
    public final void c(add addVar) {
        hz hzVar = this.g;
        yy yyVar = hzVar.V;
        ez ezVar = hzVar.b;
        if (Build.VERSION.SDK_INT < 30 || (addVar.a.c() & 8) == 0) {
            return;
        }
        hzVar.U = true;
        ezVar.removeCallbacks(yyVar);
        ezVar.postDelayed(yyVar, 150L);
    }

    @Override // ncd
    public final fza e(add addVar, fza fzaVar) {
        if ((addVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.e(addVar, fzaVar);
        return fzaVar;
    }
}
