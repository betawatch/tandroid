// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class qz9 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new qz9());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((rz9) view).h((mn0) yrcVar.H, (pz9) yrcVar.I);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new rz9(i, z6cVar, context);
    }

    @Override // xrc
    public final boolean f() {
        return false;
    }
}
