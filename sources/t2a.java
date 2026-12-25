// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class t2a extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new t2a());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((v2a) view).d((mn0) yrcVar.H, (s2a) yrcVar.I, yrcVar.s);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        v2a v2aVar = new v2a(context, z6cVar);
        v2aVar.setBackground(new hx9(d7c.u0(d7c.X5, z6cVar)));
        return v2aVar;
    }

    @Override // xrc
    public final boolean f() {
        return false;
    }
}
