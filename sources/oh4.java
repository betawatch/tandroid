// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oh4 extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new oh4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        vh4 vh4Var = (vh4) view;
        vh4Var.f0 = z;
        vh4Var.setHost(ptcVar instanceof rh4 ? (rh4) ptcVar : null);
        if (vh4Var.N0 != 0.0f) {
            vh4Var.N0 = 0.0f;
            vh4Var.invalidate();
        }
        vh4Var.setScrimHidden(false);
        vh4Var.x((qh7) yrcVar.H, (ArrayList) yrcVar.I);
        vh4Var.invalidate();
    }

    @Override // xrc
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.H == yrcVar2.H && Objects.equals(yrcVar.I, yrcVar2.I) && yrcVar.j == yrcVar2.j;
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new vh4(i, z6cVar, context);
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.d == yrcVar2.d && yrcVar.C == yrcVar2.C;
    }
}
