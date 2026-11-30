// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nn9 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new nn9());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        on9 on9Var = (on9) view;
        on9Var.set((TL_iv.RichMessage) accVar.H);
        on9Var.setTranslationLoading(accVar.e);
    }

    @Override // zbc
    public final boolean c(acc accVar, acc accVar2) {
        return accVar.d == accVar2.d && accVar.H == accVar2.H && accVar.e == accVar2.e;
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        on9 on9Var = new on9(i, trbVar, context);
        on9Var.setPadding(hl.M(20.0f), 0, hl.M(20.0f), hl.M(16.0f));
        return on9Var;
    }

    @Override // zbc
    public final boolean e(acc accVar, acc accVar2) {
        return accVar.d == accVar2.d;
    }
}
