// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ol9 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new ol9());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        pl9 pl9Var = (pl9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) zhcVar.H;
        int i = zhcVar.A;
        String str = (String) zhcVar.m;
        boolean z2 = zhcVar.e;
        db9 db9Var = pl9Var.c;
        nl9 nl9Var = pl9Var.d0;
        if (nl9Var == null || pl9Var.c0 != stargiftattributemodel.document.id) {
            pl9Var.c0 = stargiftattributemodel.document.id;
            if (nl9Var != null) {
                nl9Var.o(db9Var);
            }
            pl9Var.d0 = new nl9(3, pl9Var.b0, stargiftattributemodel.document);
        }
        if (db9Var.isAttachedToWindow()) {
            pl9Var.d0.b(db9Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = bm.x1(charSequence, str, pl9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new whc(bm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        pl9Var.k(charSequence, 0, pl9Var.d0);
        pl9Var.setChecked(z2);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new pl9(i, rxbVar, context);
    }
}
