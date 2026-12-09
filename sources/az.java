// default package

import android.os.Build;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class az extends qad {
    public final /* synthetic */ iz g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az(iz izVar, fz fzVar) {
        super(fzVar);
        this.g = izVar;
    }

    @Override // qad
    public final void b(dbd dbdVar) {
        if ((dbdVar.a.c() & 8) != 0) {
            iz izVar = this.g;
            izVar.U = false;
            izVar.b.removeCallbacks(izVar.V);
        }
        super.b(dbdVar);
    }

    @Override // qad
    public final void c(dbd dbdVar) {
        iz izVar = this.g;
        yy yyVar = izVar.V;
        fz fzVar = izVar.b;
        if (Build.VERSION.SDK_INT < 30 || (dbdVar.a.c() & 8) == 0) {
            return;
        }
        izVar.U = true;
        fzVar.removeCallbacks(yyVar);
        fzVar.postDelayed(yyVar, 150L);
    }

    @Override // qad
    public final yxa e(dbd dbdVar, yxa yxaVar) {
        if ((dbdVar.a.c() & 8) != 0) {
            iz izVar = this.g;
            izVar.U = false;
            izVar.b.removeCallbacks(izVar.V);
        }
        super.e(dbdVar, yxaVar);
        return yxaVar;
    }
}
