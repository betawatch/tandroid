// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ho9 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new ho9());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        io9 io9Var = (io9) view;
        wl0 wl0Var = (wl0) zhcVar.H;
        pq9 pq9Var = (pq9) zhcVar.I;
        vo9 vo9Var = io9Var.d;
        boolean z2 = io9Var.f != wl0Var;
        io9Var.f = wl0Var;
        io9Var.h = pq9Var;
        TL_iv.PageBlock pageBlock = wl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            io9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = ev9.r(pageblockdetails.title, null, true);
            if (!wl0Var.s) {
                wl0Var.s = true;
                wl0Var.r = r.length() == 0 || (ev9.q(0, r.length(), r) & 1) != 0;
            }
            vo9Var.setAutoBold(wl0Var.r);
            if (z2 || !String.valueOf(vo9Var.getText()).equals(ev9.l(pageblockdetails.title))) {
                vo9Var.setTextSilently(r);
                vo9Var.f();
            }
        }
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new io9(context, rxbVar);
    }

    @Override // yhc
    public final boolean f() {
        return false;
    }
}
