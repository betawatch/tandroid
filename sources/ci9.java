// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ci9 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new ci9());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        bi9 bi9Var;
        di9 di9Var = (di9) view;
        TL_stars.StarGift starGift = (TL_stars.StarGift) becVar.H;
        String str = (String) becVar.m;
        boolean z2 = becVar.e;
        n79 n79Var = di9Var.c;
        TLRPC.Document document = starGift.getDocument();
        if (document != null && ((bi9Var = di9Var.b0) == null || di9Var.a0 != document.id)) {
            di9Var.a0 = document.id;
            if (bi9Var != null) {
                bi9Var.o(n79Var);
            }
            di9Var.b0 = new bi9(3, di9Var.W, document);
        }
        if (di9Var.b0 != null && n79Var.isAttachedToWindow()) {
            di9Var.b0.b(n79Var);
        }
        CharSequence charSequence = starGift.title;
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.isEmpty(str)) {
            charSequence = ol.v1(charSequence, str, di9Var.P);
        }
        if (starGift.availability_resale > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) of6.E(starGift.availability_resale, ','));
            spannableStringBuilder.setSpan(new ydc(ol.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        di9Var.j(charSequence, 0, di9Var.b0);
        di9Var.setChecked(z2);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new di9(i, rtbVar, context);
    }
}
