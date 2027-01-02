// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jd9 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new jd9());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        kd9 kd9Var = (kd9) view;
        swc swcVar = (swc) zefVar.H;
        int i = zefVar.A;
        String str = (String) zefVar.m;
        boolean z2 = zefVar.e;
        p39 p39Var = kd9Var.c;
        sv8 sv8Var = kd9Var.g0;
        if (sv8Var == null || kd9Var.f0 != swcVar.document.id) {
            kd9Var.f0 = swcVar.document.id;
            if (sv8Var != null) {
                sv8Var.o(p39Var);
            }
            kd9Var.g0 = new sv8(3, kd9Var.e0, swcVar.document, (byte) 1);
        }
        if (p39Var.isAttachedToWindow()) {
            kd9Var.g0.b(p39Var);
        }
        CharSequence charSequence = swcVar.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = pm.y1(charSequence, str, kd9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new wef(pm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        kd9Var.k(charSequence, 0, kd9Var.g0);
        kd9Var.setChecked(z2);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new kd9(i, aveVar, context);
    }
}
