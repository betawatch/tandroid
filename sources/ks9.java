// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ks9 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new ks9());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        ls9 ls9Var = (ls9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) zqcVar.H;
        int i = zqcVar.A;
        String str = (String) zqcVar.m;
        boolean z2 = zqcVar.e;
        ls9Var.getClass();
        ShapeDrawable H = j6c.H(cm.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = cm.x1(charSequence, str, ls9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new wqc(cm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        ls9Var.k(charSequence, 0, H);
        ls9Var.setChecked(z2);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        ls9 ls9Var = new ls9(0, f6cVar, context, false, false);
        ls9Var.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
        ls9Var.c(j6c.y8, j6c.z8);
        ls9Var.h(-1, PorterDuff.Mode.MULTIPLY);
        ls9Var.c.setTranslationX(cm.M(2.0f));
        ls9Var.a(2);
        ls9Var.setBackground(null);
        return ls9Var;
    }
}
