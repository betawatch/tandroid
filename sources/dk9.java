// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dk9 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new dk9());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        ek9 ek9Var = (ek9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) yfcVar.H;
        int i = yfcVar.A;
        String str = (String) yfcVar.m;
        boolean z2 = yfcVar.e;
        nvb nvbVar = ek9Var.P;
        g99 g99Var = ek9Var.c;
        ck9 ck9Var = ek9Var.d0;
        if (ck9Var == null || ek9Var.c0 != stargiftattributepattern.document.id) {
            ek9Var.c0 = stargiftattributepattern.document.id;
            if (ck9Var != null) {
                ck9Var.o(g99Var);
            }
            ck9 ck9Var2 = new ck9(3, ek9Var.b0, stargiftattributepattern.document);
            ek9Var.d0 = ck9Var2;
            qwb.x(ek9Var, ck9Var2, svb.E8, nvbVar, PorterDuff.Mode.SRC_IN);
        }
        if (g99Var.isAttachedToWindow()) {
            ek9Var.d0.b(g99Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = ul.w1(charSequence, str, nvbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new vfc(ul.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        ek9Var.k(charSequence, 0, ek9Var.d0);
        ek9Var.setChecked(z2);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new ek9(i, nvbVar, context);
    }
}
