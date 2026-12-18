// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class kv9 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new kv9());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        lv9 lv9Var = (lv9) view;
        mm0 mm0Var = (mm0) zqcVar.H;
        sx9 sx9Var = (sx9) zqcVar.I;
        yv9 yv9Var = lv9Var.d;
        boolean z2 = lv9Var.f != mm0Var;
        lv9Var.f = mm0Var;
        lv9Var.h = sx9Var;
        TL_iv.PageBlock pageBlock = mm0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDetails) {
            TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
            lv9Var.c.a(pageblockdetails.open ? 0.0f : 1.0f);
            SpannableStringBuilder r = i2a.r(pageblockdetails.title, null, true);
            if (!mm0Var.s) {
                mm0Var.s = true;
                mm0Var.r = r.length() == 0 || (i2a.q(0, r.length(), r) & 1) != 0;
            }
            yv9Var.setAutoBold(mm0Var.r);
            if (z2 || !String.valueOf(yv9Var.getText()).equals(i2a.l(pageblockdetails.title))) {
                yv9Var.setTextSilently(r);
                yv9Var.f();
            }
        }
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new lv9(context, f6cVar);
    }

    @Override // yqc
    public final boolean f() {
        return false;
    }
}
