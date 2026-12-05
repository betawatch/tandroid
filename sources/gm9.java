// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class gm9 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new gm9());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        hm9 hm9Var = (hm9) view;
        kl0 kl0Var = (kl0) rfcVar.H;
        mo9 mo9Var = (mo9) rfcVar.I;
        tm9 tm9Var = hm9Var.d;
        boolean z2 = hm9Var.f != kl0Var;
        hm9Var.f = kl0Var;
        hm9Var.h = mo9Var;
        TL_iv.PageBlock pageBlock = kl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            hm9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = bt9.r(pageblockdetails.title, null, true);
            if (!kl0Var.s) {
                kl0Var.s = true;
                kl0Var.r = r.length() == 0 || (bt9.q(0, r.length(), r) & 1) != 0;
            }
            tm9Var.setAutoBold(kl0Var.r);
            if (z2 || !String.valueOf(tm9Var.getText()).equals(bt9.l(pageblockdetails.title))) {
                tm9Var.setTextSilently(r);
                tm9Var.f();
            }
        }
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new hm9(context, hvbVar);
    }

    @Override // qfc
    public final boolean f() {
        return false;
    }
}
