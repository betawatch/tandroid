// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class mm6 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new mm6());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((nm6) view).set((sm6) yrcVar.H);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        nm6 nm6Var = new nm6(i, context, false);
        nm6Var.setLayoutParams(new ho9(-2, -2));
        return nm6Var;
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.H == yrcVar2.H;
    }
}
