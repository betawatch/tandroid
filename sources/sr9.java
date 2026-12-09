// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sr9 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new sr9());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        tr9 tr9Var = (tr9) view;
        tr9Var.set((TL_iv.RichMessage) sgcVar.H);
        tr9Var.setTranslationLoading(sgcVar.e);
    }

    @Override // rgc
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.d == sgcVar2.d && sgcVar.H == sgcVar2.H && sgcVar.e == sgcVar2.e;
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        tr9 tr9Var = new tr9(i, iwbVar, context);
        tr9Var.setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(16.0f));
        return tr9Var;
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.d == sgcVar2.d;
    }
}
