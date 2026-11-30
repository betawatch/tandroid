// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cf9 extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new cf9());
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        bf9 bf9Var;
        df9 df9Var = (df9) view;
        TL_stars.StarGift starGift = (TL_stars.StarGift) tacVar.H;
        String str = (String) tacVar.m;
        boolean z2 = tacVar.e;
        m49 m49Var = df9Var.c;
        TLRPC.Document document = starGift.getDocument();
        if (document != null && ((bf9Var = df9Var.b0) == null || df9Var.a0 != document.id)) {
            df9Var.a0 = document.id;
            if (bf9Var != null) {
                bf9Var.o(m49Var);
            }
            df9Var.b0 = new bf9(3, df9Var.W, document);
        }
        if (df9Var.b0 != null && m49Var.isAttachedToWindow()) {
            df9Var.b0.b(m49Var);
        }
        CharSequence charSequence = starGift.title;
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.isEmpty(str)) {
            charSequence = gl.v1(charSequence, str, df9Var.P);
        }
        if (starGift.availability_resale > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) sc6.E(starGift.availability_resale, ','));
            spannableStringBuilder.setSpan(new qac(gl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        df9Var.j(charSequence, 0, df9Var.b0);
        df9Var.setChecked(z2);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new df9(i, kqbVar, context);
    }
}
