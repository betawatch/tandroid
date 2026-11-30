// default package

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class q78 extends lbb {
    public final /* synthetic */ cfb I;
    public final /* synthetic */ m88 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q78(m88 m88Var, Context context, s78 s78Var, g63 g63Var, cfb cfbVar) {
        super(context, s78Var, g63Var);
        this.J = m88Var;
        this.I = cfbVar;
    }

    @Override // lbb
    public final void b(boolean z) {
        i88 i88Var = this.J.A1;
        if (i88Var != null) {
            cfb cfbVar = ((teb) i88Var).d;
            cfbVar.i1 = z;
            cfbVar.U();
        }
    }

    @Override // lbb
    public final Bitmap getPlayingBitmap() {
        return this.J.getPlayingBitmap();
    }
}
