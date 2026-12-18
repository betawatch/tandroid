// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ss9 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new ss9());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ts9 ts9Var = (ts9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) zqcVar.H;
        int i = zqcVar.A;
        String str = (String) zqcVar.m;
        boolean z2 = zqcVar.e;
        ei9 ei9Var = ts9Var.c;
        rs9 rs9Var = ts9Var.g0;
        if (rs9Var == null || ts9Var.f0 != stargiftattributemodel.document.id) {
            ts9Var.f0 = stargiftattributemodel.document.id;
            if (rs9Var != null) {
                rs9Var.o(ei9Var);
            }
            ts9Var.g0 = new rs9(3, ts9Var.e0, stargiftattributemodel.document);
        }
        if (ei9Var.isAttachedToWindow()) {
            ts9Var.g0.b(ei9Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = cm.x1(charSequence, str, ts9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new wqc(cm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        ts9Var.k(charSequence, 0, ts9Var.g0);
        ts9Var.setChecked(z2);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new ts9(i, f6cVar, context);
    }
}
