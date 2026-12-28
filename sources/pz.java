// default package

import android.os.Build;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pz extends ezf {
    public final /* synthetic */ xz g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz(xz xzVar, uz uzVar) {
        super(uzVar);
        this.g = xzVar;
    }

    @Override // ezf
    public final void b(rzf rzfVar) {
        if ((rzfVar.a.c() & 8) != 0) {
            xz xzVar = this.g;
            xzVar.X = false;
            xzVar.b.removeCallbacks(xzVar.Y);
        }
        super.b(rzfVar);
    }

    @Override // ezf
    public final void c(rzf rzfVar) {
        xz xzVar = this.g;
        nz nzVar = xzVar.Y;
        uz uzVar = xzVar.b;
        if (Build.VERSION.SDK_INT < 30 || (rzfVar.a.c() & 8) == 0) {
            return;
        }
        xzVar.X = true;
        uzVar.removeCallbacks(nzVar);
        uzVar.postDelayed(nzVar, 150L);
    }

    @Override // ezf
    public final ck9 e(rzf rzfVar, ck9 ck9Var) {
        if ((rzfVar.a.c() & 8) != 0) {
            xz xzVar = this.g;
            xzVar.X = false;
            xzVar.b.removeCallbacks(xzVar.Y);
        }
        super.e(rzfVar, ck9Var);
        return ck9Var;
    }
}
