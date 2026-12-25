// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bt2 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new bt2());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        long j = yrcVar.C;
        ((ct2) view).a((int) j, (int) (j >>> 32), yrcVar.k, yrcVar.m, yrcVar.o, yrcVar.r);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new ct2(z6cVar, context, false);
    }
}
