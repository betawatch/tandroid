// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ak9 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new ak9());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        bk9 bk9Var = (bk9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) yfcVar.H;
        int i = yfcVar.A;
        String str = (String) yfcVar.m;
        boolean z2 = yfcVar.e;
        g99 g99Var = bk9Var.c;
        zj9 zj9Var = bk9Var.d0;
        if (zj9Var == null || bk9Var.c0 != stargiftattributemodel.document.id) {
            bk9Var.c0 = stargiftattributemodel.document.id;
            if (zj9Var != null) {
                zj9Var.o(g99Var);
            }
            bk9Var.d0 = new zj9(3, bk9Var.b0, stargiftattributemodel.document);
        }
        if (g99Var.isAttachedToWindow()) {
            bk9Var.d0.b(g99Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = ul.w1(charSequence, str, bk9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new vfc(ul.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        bk9Var.k(charSequence, 0, bk9Var.d0);
        bk9Var.setChecked(z2);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new bk9(i, nvbVar, context);
    }
}
