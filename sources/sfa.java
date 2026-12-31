// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sfa extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new sfa());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        Object obj = affVar.H;
        if (obj instanceof fx8) {
            fx8 fx8Var = (fx8) obj;
            ((ufa) view).b(affVar.m, fx8Var.d, fx8Var.e, z);
        } else if (obj instanceof tf7) {
            ((ufa) view).a(affVar.m, ((tf7) obj).b, true, z);
        }
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new ufa(context);
    }
}
