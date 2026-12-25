// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class jv9 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new jv9());
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ((kv9) view).j((mn0) yrcVar.H, (uy9) yrcVar.I);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        kv9 kv9Var = new kv9(i, z6cVar, context);
        kv9Var.setBackground(new hx9(d7c.u0(d7c.X5, z6cVar)));
        return kv9Var;
    }

    @Override // xrc
    public final boolean f() {
        return false;
    }
}
