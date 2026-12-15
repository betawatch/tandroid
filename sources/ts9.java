// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ts9 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new ts9());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        us9 us9Var = (us9) view;
        us9Var.set((TL_iv.RichMessage) gicVar.H);
        us9Var.setTranslationLoading(gicVar.e);
    }

    @Override // fic
    public final boolean c(gic gicVar, gic gicVar2) {
        return gicVar.d == gicVar2.d && gicVar.H == gicVar2.H && gicVar.e == gicVar2.e;
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        us9 us9Var = new us9(i, yxbVar, context);
        us9Var.setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(16.0f));
        return us9Var;
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        return gicVar.d == gicVar2.d;
    }
}
