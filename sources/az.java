// default package

import android.os.Build;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class az extends lcd {
    public final /* synthetic */ hz g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az(hz hzVar, ez ezVar) {
        super(ezVar);
        this.g = hzVar;
    }

    @Override // lcd
    public final void b(ycd ycdVar) {
        if ((ycdVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.b(ycdVar);
    }

    @Override // lcd
    public final void c(ycd ycdVar) {
        hz hzVar = this.g;
        yy yyVar = hzVar.V;
        ez ezVar = hzVar.b;
        if (Build.VERSION.SDK_INT < 30 || (ycdVar.a.c() & 8) == 0) {
            return;
        }
        hzVar.U = true;
        ezVar.removeCallbacks(yyVar);
        ezVar.postDelayed(yyVar, 150L);
    }

    @Override // lcd
    public final eza e(ycd ycdVar, eza ezaVar) {
        if ((ycdVar.a.c() & 8) != 0) {
            hz hzVar = this.g;
            hzVar.U = false;
            hzVar.b.removeCallbacks(hzVar.V);
        }
        super.e(ycdVar, ezaVar);
        return ezaVar;
    }
}
