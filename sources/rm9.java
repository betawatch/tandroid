// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class rm9 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new rm9());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        sm9 sm9Var = (sm9) view;
        ql0 ql0Var = (ql0) yfcVar.H;
        xo9 xo9Var = (xo9) yfcVar.I;
        en9 en9Var = sm9Var.d;
        boolean z2 = sm9Var.f != ql0Var;
        sm9Var.f = ql0Var;
        sm9Var.h = xo9Var;
        TL_iv.PageBlock pageBlock = ql0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            sm9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = mt9.r(pageblockdetails.title, null, true);
            if (!ql0Var.s) {
                ql0Var.s = true;
                ql0Var.r = r.length() == 0 || (mt9.q(0, r.length(), r) & 1) != 0;
            }
            en9Var.setAutoBold(ql0Var.r);
            if (z2 || !String.valueOf(en9Var.getText()).equals(mt9.l(pageblockdetails.title))) {
                en9Var.setTextSilently(r);
                en9Var.f();
            }
        }
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new sm9(context, nvbVar);
    }

    @Override // xfc
    public final boolean f() {
        return false;
    }
}
