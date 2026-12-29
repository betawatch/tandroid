// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pm9 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new pm9());
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        qm9 qm9Var = (qm9) view;
        lsc lscVar = (lsc) v6fVar.H;
        int i = v6fVar.A;
        String str = (String) v6fVar.m;
        boolean z2 = v6fVar.e;
        lc9 lc9Var = qm9Var.c;
        om9 om9Var = qm9Var.g0;
        if (om9Var == null || qm9Var.f0 != lscVar.document.id) {
            qm9Var.f0 = lscVar.document.id;
            if (om9Var != null) {
                om9Var.o(lc9Var);
            }
            qm9Var.g0 = new om9(3, qm9Var.e0, lscVar.document);
        }
        if (lc9Var.isAttachedToWindow()) {
            qm9Var.g0.b(lc9Var);
        }
        CharSequence charSequence = lscVar.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = nm.y1(charSequence, str, qm9Var.S);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new s6f(nm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        qm9Var.k(charSequence, 0, qm9Var.g0);
        qm9Var.setChecked(z2);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new qm9(i, uleVar, context);
    }
}
