// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class cl8 extends rqb {
    public final /* synthetic */ kub L;
    public final /* synthetic */ xl8 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl8(xl8 xl8Var, Context context, el8 el8Var, y93 y93Var, kub kubVar) {
        super(context, el8Var, y93Var);
        this.M = xl8Var;
        this.L = kubVar;
    }

    @Override // rqb
    public final void b(boolean z) {
        tl8 tl8Var = this.M.u1;
        if (tl8Var != null) {
            kub kubVar = ((bub) tl8Var).d;
            kubVar.l1 = z;
            kubVar.U();
        }
    }

    @Override // rqb
    public final Bitmap getPlayingBitmap() {
        return this.M.getPlayingBitmap();
    }
}
