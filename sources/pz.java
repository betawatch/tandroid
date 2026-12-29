// default package

import android.os.Build;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pz extends y2g {
    public final /* synthetic */ xz g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz(xz xzVar, uz uzVar) {
        super(uzVar);
        this.g = xzVar;
    }

    @Override // y2g
    public final void b(m3g m3gVar) {
        if ((m3gVar.a.c() & 8) != 0) {
            xz xzVar = this.g;
            xzVar.X = false;
            xzVar.b.removeCallbacks(xzVar.Y);
        }
        super.b(m3gVar);
    }

    @Override // y2g
    public final void c(m3g m3gVar) {
        xz xzVar = this.g;
        nz nzVar = xzVar.Y;
        uz uzVar = xzVar.b;
        if (Build.VERSION.SDK_INT < 30 || (m3gVar.a.c() & 8) == 0) {
            return;
        }
        xzVar.X = true;
        uzVar.removeCallbacks(nzVar);
        uzVar.postDelayed(nzVar, 150L);
    }

    @Override // y2g
    public final ul9 e(m3g m3gVar, ul9 ul9Var) {
        if ((m3gVar.a.c() & 8) != 0) {
            xz xzVar = this.g;
            xzVar.X = false;
            xzVar.b.removeCallbacks(xzVar.Y);
        }
        super.e(m3gVar, ul9Var);
        return ul9Var;
    }
}
