// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sqb extends xrc {
    public static final /* synthetic */ int c = 0;
    public ov2 b;

    static {
        xrc.h(new sqb());
    }

    @Override // xrc
    public final void a(un9 un9Var, View view, yrc yrcVar) {
        ((d1b) view).l(yrcVar != null && yrcVar.h, false);
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        d1b d1bVar = (d1b) view;
        d1bVar.k(yrcVar.w, (qh7) yrcVar.H, false);
        d1bVar.j(yrcVar.e, false);
        d1bVar.l(yrcVar.h, false);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        if (this.b == null) {
            this.b = new ov2(context, z6cVar);
        }
        d1b d1bVar = new d1b(context, this.b, i);
        d1bVar.A0 = true;
        d1bVar.h0 = true;
        return d1bVar;
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.r == yrcVar2.r && yrcVar.e == yrcVar2.e && yrcVar.C == yrcVar2.C;
    }
}
