// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gm9 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new gm9());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        hm9 hm9Var = (hm9) view;
        hm9Var.set((TL_iv.RichMessage) tacVar.H);
        hm9Var.setTranslationLoading(tacVar.e);
    }

    @Override // sac
    public final boolean c(tac tacVar, tac tacVar2) {
        return tacVar.d == tacVar2.d && tacVar.H == tacVar2.H && tacVar.e == tacVar2.e;
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        hm9 hm9Var = new hm9(i, kqbVar, context);
        hm9Var.setPadding(gl.M(20.0f), 0, gl.M(20.0f), gl.M(16.0f));
        return hm9Var;
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        return tacVar.d == tacVar2.d;
    }
}
