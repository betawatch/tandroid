// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sg9 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new sg9());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        tg9 tg9Var = (tg9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) accVar.H;
        int i = accVar.A;
        String str = (String) accVar.m;
        boolean z2 = accVar.e;
        trb trbVar = tg9Var.P;
        s59 s59Var = tg9Var.c;
        rg9 rg9Var = tg9Var.b0;
        if (rg9Var == null || tg9Var.a0 != stargiftattributepattern.document.id) {
            tg9Var.a0 = stargiftattributepattern.document.id;
            if (rg9Var != null) {
                rg9Var.o(s59Var);
            }
            rg9 rg9Var2 = new rg9(3, tg9Var.W, stargiftattributepattern.document);
            tg9Var.b0 = rg9Var2;
            vsb.x(tg9Var, rg9Var2, xrb.E8, trbVar, PorterDuff.Mode.SRC_IN);
        }
        if (s59Var.isAttachedToWindow()) {
            tg9Var.b0.b(s59Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = hl.v1(charSequence, str, trbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new xbc(hl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        tg9Var.j(charSequence, 0, tg9Var.b0);
        tg9Var.setChecked(z2);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new tg9(i, trbVar, context);
    }
}
