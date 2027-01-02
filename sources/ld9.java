// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ld9 extends yef {
    public static final /* synthetic */ int b = 0;

    static {
        yef.h(new ld9());
    }

    @Override // yef
    public final void b(View view, zef zefVar, boolean z, jgf jgfVar, ogf ogfVar) {
        md9 md9Var = (md9) view;
        wwc wwcVar = (wwc) zefVar.H;
        int i = zefVar.A;
        String str = (String) zefVar.m;
        boolean z2 = zefVar.e;
        ave aveVar = md9Var.S;
        p39 p39Var = md9Var.c;
        sv8 sv8Var = md9Var.g0;
        if (sv8Var == null || md9Var.f0 != wwcVar.document.id) {
            md9Var.f0 = wwcVar.document.id;
            if (sv8Var != null) {
                sv8Var.o(p39Var);
            }
            sv8 sv8Var2 = new sv8(3, md9Var.e0, wwcVar.document, (byte) 2);
            md9Var.g0 = sv8Var2;
            fwe.x(md9Var, sv8Var2, eve.y8, aveVar, PorterDuff.Mode.SRC_IN);
        }
        if (p39Var.isAttachedToWindow()) {
            md9Var.g0.b(p39Var);
        }
        CharSequence charSequence = wwcVar.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = pm.y1(charSequence, str, aveVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new wef(pm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        md9Var.k(charSequence, 0, md9Var.g0);
        md9Var.setChecked(z2);
    }

    @Override // yef
    public final View d(Context context, a89 a89Var, int i, ave aveVar) {
        return new md9(i, aveVar, context);
    }
}
