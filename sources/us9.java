// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class us9 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new us9());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        vs9 vs9Var = (vs9) view;
        vs9Var.set((TL_iv.RichMessage) iicVar.H);
        vs9Var.setTranslationLoading(iicVar.e);
    }

    @Override // hic
    public final boolean c(iic iicVar, iic iicVar2) {
        return iicVar.d == iicVar2.d && iicVar.H == iicVar2.H && iicVar.e == iicVar2.e;
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        vs9 vs9Var = new vs9(i, aybVar, context);
        vs9Var.setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(16.0f));
        return vs9Var;
    }

    @Override // hic
    public final boolean e(iic iicVar, iic iicVar2) {
        return iicVar.d == iicVar2.d;
    }
}
