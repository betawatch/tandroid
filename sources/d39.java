// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class d39 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new d39());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        dd6 dd6Var = (dd6) view;
        dd6Var.setGravity(zhcVar.A);
        Object obj = zhcVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = zhcVar.H;
            xyb.X(dd6Var, intValue, obj2 instanceof rxb ? (rxb) obj2 : null);
        } else {
            wyb wybVar = xyb.a;
            dd6Var.setTag(R.id.theme_bind, null);
            dd6Var.setTextColor((int) zhcVar.C);
        }
        dd6Var.setTextSize(1, zhcVar.B);
        dd6Var.setTypeface(zhcVar.r ? bm.o() : null);
        int i = zhcVar.i;
        dd6Var.setPadding(i, 0, i, zhcVar.k);
        dd6Var.setText(zhcVar.m);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new k31(context, null, (byte) 7);
    }
}
