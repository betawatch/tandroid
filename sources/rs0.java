// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rs0 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new rs0());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        ss0 ss0Var = (ss0) view;
        xbf xbfVar = (xbf) affVar.H;
        ss0Var.a.setText(xbfVar.b);
        ss0Var.b.setText(xbfVar.c);
        if (ss0Var.c != z) {
            ss0Var.invalidate();
        }
        ss0Var.c = z;
        ss0Var.setWillNotDraw(!z);
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new ss0(context);
    }
}
