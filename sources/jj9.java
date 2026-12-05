// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jj9 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new jj9());
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        ij9 ij9Var;
        kj9 kj9Var = (kj9) view;
        TL_stars.StarGift starGift = (TL_stars.StarGift) rfcVar.H;
        String str = (String) rfcVar.m;
        boolean z2 = rfcVar.e;
        x89 x89Var = kj9Var.c;
        TLRPC.Document document = starGift.getDocument();
        if (document != null && ((ij9Var = kj9Var.b0) == null || kj9Var.a0 != document.id)) {
            kj9Var.a0 = document.id;
            if (ij9Var != null) {
                ij9Var.o(x89Var);
            }
            kj9Var.b0 = new ij9(3, kj9Var.W, document);
        }
        if (kj9Var.b0 != null && x89Var.isAttachedToWindow()) {
            kj9Var.b0.b(x89Var);
        }
        CharSequence charSequence = starGift.title;
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.isEmpty(str)) {
            charSequence = pl.w1(charSequence, str, kj9Var.P);
        }
        if (starGift.availability_resale > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) ag6.E(starGift.availability_resale, ','));
            spannableStringBuilder.setSpan(new ofc(pl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        kj9Var.j(charSequence, 0, kj9Var.b0);
        kj9Var.setChecked(z2);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new kj9(i, hvbVar, context);
    }
}
