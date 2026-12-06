// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class hc8 extends mgb {
    public final /* synthetic */ dkb I;
    public final /* synthetic */ dd8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc8(dd8 dd8Var, Context context, kc8 kc8Var, b83 b83Var, dkb dkbVar) {
        super(context, kc8Var, b83Var);
        this.J = dd8Var;
        this.I = dkbVar;
    }

    @Override // mgb
    public final void b(boolean z) {
        zc8 zc8Var = this.J.q1;
        if (zc8Var != null) {
            dkb dkbVar = ((ujb) zc8Var).d;
            dkbVar.i1 = z;
            dkbVar.U();
        }
    }

    @Override // mgb
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
