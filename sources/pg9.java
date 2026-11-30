// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pg9 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new pg9());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        qg9 qg9Var = (qg9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) accVar.H;
        int i = accVar.A;
        String str = (String) accVar.m;
        boolean z2 = accVar.e;
        s59 s59Var = qg9Var.c;
        og9 og9Var = qg9Var.b0;
        if (og9Var == null || qg9Var.a0 != stargiftattributemodel.document.id) {
            qg9Var.a0 = stargiftattributemodel.document.id;
            if (og9Var != null) {
                og9Var.o(s59Var);
            }
            qg9Var.b0 = new og9(3, qg9Var.W, stargiftattributemodel.document);
        }
        if (s59Var.isAttachedToWindow()) {
            qg9Var.b0.b(s59Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = hl.v1(charSequence, str, qg9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new xbc(hl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        qg9Var.j(charSequence, 0, qg9Var.b0);
        qg9Var.setChecked(z2);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new qg9(i, trbVar, context);
    }
}
