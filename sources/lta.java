// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lta extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new lta());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((mta) view).set(yrcVar.A);
    }

    @Override // xrc
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.A == yrcVar2.A;
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new mta(context, z6cVar);
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.d == yrcVar2.d;
    }
}
