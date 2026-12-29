// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sm9 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new sm9());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        tm9 tm9Var = (tm9) view;
        psc pscVar = (psc) v6fVar.H;
        int i = v6fVar.A;
        String str = (String) v6fVar.m;
        boolean z2 = v6fVar.e;
        ule uleVar = tm9Var.S;
        lc9 lc9Var = tm9Var.c;
        rm9 rm9Var = tm9Var.g0;
        if (rm9Var == null || tm9Var.f0 != pscVar.document.id) {
            tm9Var.f0 = pscVar.document.id;
            if (rm9Var != null) {
                rm9Var.o(lc9Var);
            }
            rm9 rm9Var2 = new rm9(3, tm9Var.e0, pscVar.document);
            tm9Var.g0 = rm9Var2;
            ane.x(tm9Var, rm9Var2, yle.y8, uleVar, PorterDuff.Mode.SRC_IN);
        }
        if (lc9Var.isAttachedToWindow()) {
            tm9Var.g0.b(lc9Var);
        }
        CharSequence charSequence = pscVar.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = nm.y1(charSequence, str, uleVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new s6f(nm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        tm9Var.k(charSequence, 0, tm9Var.g0);
        tm9Var.setChecked(z2);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new tm9(i, uleVar, context);
    }
}
