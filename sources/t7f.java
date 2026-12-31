// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t7f extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new t7f());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        u7f u7fVar = (u7f) view;
        boolean z2 = false;
        if (affVar.s) {
            u7fVar.f();
        } else {
            Object obj = affVar.H;
            if (obj == null) {
                if (affVar.d == -2) {
                    u7fVar.c();
                } else {
                    u7fVar.d((affVar.z & 1) != 0, affVar.r, affVar.e);
                }
            } else if (obj instanceof fyb) {
                boolean z3 = affVar.J;
                long j = affVar.y;
                if (z3) {
                    u7fVar.b(j, (fyb) obj, affVar.e);
                } else {
                    u7fVar.g(j, (fyb) obj, affVar.e);
                }
            }
        }
        u7fVar.P = o3h.a(affVar.z, 8) ? pm.M(10.0f) : 0;
        if (pgfVar != null && pgfVar.n3 && u7fVar.s) {
            z2 = true;
        }
        u7fVar.setReorder(z2);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new u7f(i, wueVar, context);
    }
}
