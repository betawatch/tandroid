// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class fq2 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new fq2());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        view.requestLayout();
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        gq2 gq2Var = new gq2(context, z6cVar, (byte) 0);
        gq2Var.setIsSingleCell(true);
        gq2Var.setViewType(35);
        return gq2Var;
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.d == yrcVar2.d;
    }

    @Override // xrc
    public final boolean f() {
        return false;
    }
}
