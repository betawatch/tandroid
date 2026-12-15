// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rl9 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new rl9());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        sl9 sl9Var = (sl9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) zhcVar.H;
        int i = zhcVar.A;
        String str = (String) zhcVar.m;
        boolean z2 = zhcVar.e;
        rxb rxbVar = sl9Var.P;
        db9 db9Var = sl9Var.c;
        ql9 ql9Var = sl9Var.d0;
        if (ql9Var == null || sl9Var.c0 != stargiftattributepattern.document.id) {
            sl9Var.c0 = stargiftattributepattern.document.id;
            if (ql9Var != null) {
                ql9Var.o(db9Var);
            }
            ql9 ql9Var2 = new ql9(3, sl9Var.b0, stargiftattributepattern.document);
            sl9Var.d0 = ql9Var2;
            xyb.x(sl9Var, ql9Var2, vxb.y8, rxbVar, PorterDuff.Mode.SRC_IN);
        }
        if (db9Var.isAttachedToWindow()) {
            sl9Var.d0.b(db9Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = bm.x1(charSequence, str, rxbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new whc(bm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        sl9Var.k(charSequence, 0, sl9Var.d0);
        sl9Var.setChecked(z2);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new sl9(i, rxbVar, context);
    }
}
