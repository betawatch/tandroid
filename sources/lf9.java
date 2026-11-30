// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lf9 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new lf9());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        mf9 mf9Var = (mf9) view;
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) tacVar.H;
        int i = tacVar.A;
        String str = (String) tacVar.m;
        boolean z2 = tacVar.e;
        kqb kqbVar = mf9Var.P;
        m49 m49Var = mf9Var.c;
        kf9 kf9Var = mf9Var.b0;
        if (kf9Var == null || mf9Var.a0 != stargiftattributepattern.document.id) {
            mf9Var.a0 = stargiftattributepattern.document.id;
            if (kf9Var != null) {
                kf9Var.o(m49Var);
            }
            kf9 kf9Var2 = new kf9(3, mf9Var.W, stargiftattributepattern.document);
            mf9Var.b0 = kf9Var2;
            nrb.x(mf9Var, kf9Var2, pqb.E8, kqbVar, PorterDuff.Mode.SRC_IN);
        }
        if (m49Var.isAttachedToWindow()) {
            mf9Var.b0.b(m49Var);
        }
        CharSequence charSequence = stargiftattributepattern.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = gl.v1(charSequence, str, kqbVar);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new qac(gl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        mf9Var.j(charSequence, 0, mf9Var.b0);
        mf9Var.setChecked(z2);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new mf9(i, kqbVar, context);
    }
}
