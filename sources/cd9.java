// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cd9 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new cd9());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        dd9 dd9Var = (dd9) view;
        qwc qwcVar = (qwc) zefVar.H;
        int i = zefVar.A;
        String str = (String) zefVar.m;
        boolean z2 = zefVar.e;
        dd9Var.getClass();
        ShapeDrawable I = eve.I(pm.M(20.0f), qwcVar.center_color | (-16777216));
        CharSequence charSequence = qwcVar.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = pm.y1(charSequence, str, dd9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new wef(pm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        dd9Var.k(charSequence, 0, I);
        dd9Var.setChecked(z2);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        dd9 dd9Var = new dd9(0, aveVar, context, false, false);
        dd9Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        dd9Var.c(eve.y8, eve.z8);
        dd9Var.h(-1, PorterDuff.Mode.MULTIPLY);
        dd9Var.c.setTranslationX(pm.M(2.0f));
        dd9Var.a(2);
        dd9Var.setBackground(null);
        return dd9Var;
    }
}
