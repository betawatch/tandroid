// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class ag8 extends ykb {
    public final /* synthetic */ qob I;
    public final /* synthetic */ vg8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag8(vg8 vg8Var, Context context, cg8 cg8Var, n83 n83Var, qob qobVar) {
        super(context, cg8Var, n83Var);
        this.J = vg8Var;
        this.I = qobVar;
    }

    @Override // ykb
    public final void b(boolean z) {
        rg8 rg8Var = this.J.r1;
        if (rg8Var != null) {
            qob qobVar = ((hob) rg8Var).d;
            qobVar.i1 = z;
            qobVar.U();
        }
    }

    @Override // ykb
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
