// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hm9 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new hm9());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        im9 im9Var = (im9) view;
        jsc jscVar = (jsc) v6fVar.H;
        int i = v6fVar.A;
        String str = (String) v6fVar.m;
        boolean z2 = v6fVar.e;
        im9Var.getClass();
        ShapeDrawable I = yle.I(nm.M(20.0f), jscVar.center_color | (-16777216));
        CharSequence charSequence = jscVar.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = nm.y1(charSequence, str, im9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new s6f(nm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        im9Var.k(charSequence, 0, I);
        im9Var.setChecked(z2);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        im9 im9Var = new im9(0, uleVar, context, false, false);
        im9Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        im9Var.c(yle.y8, yle.z8);
        im9Var.h(-1, PorterDuff.Mode.MULTIPLY);
        im9Var.c.setTranslationX(nm.M(2.0f));
        im9Var.a(2);
        im9Var.setBackground(null);
        return im9Var;
    }
}
