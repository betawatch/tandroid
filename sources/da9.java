// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class da9 extends zef {
    public static final /* synthetic */ int b = 0;

    static {
        zef.h(new da9());
    }

    @Override // zef
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        f97 f97Var = (f97) view;
        f97Var.a((TLObject) affVar.H, affVar.A, true);
        f97Var.setOnClickListener(affVar.E);
    }

    @Override // zef
    public final boolean c(aff affVar, aff affVar2) {
        return affVar.C == affVar2.C;
    }

    @Override // zef
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        f97 f97Var = new f97(context);
        f97Var.setBackground(ave.L0(false));
        return f97Var;
    }

    @Override // zef
    public final boolean e(aff affVar, aff affVar2) {
        return affVar.C == affVar2.C;
    }
}
