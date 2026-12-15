// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qs9 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new qs9());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        rs9 rs9Var = (rs9) view;
        rs9Var.set((TL_iv.RichMessage) zhcVar.H);
        rs9Var.setTranslationLoading(zhcVar.e);
    }

    @Override // yhc
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.d == zhcVar2.d && zhcVar.H == zhcVar2.H && zhcVar.e == zhcVar2.e;
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        rs9 rs9Var = new rs9(i, rxbVar, context);
        rs9Var.setPadding(bm.M(20.0f), 0, bm.M(20.0f), bm.M(16.0f));
        return rs9Var;
    }

    @Override // yhc
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.d == zhcVar2.d;
    }
}
