// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uj9 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new uj9());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        tj9 tj9Var;
        vj9 vj9Var = (vj9) view;
        TL_stars.StarGift starGift = (TL_stars.StarGift) yfcVar.H;
        String str = (String) yfcVar.m;
        boolean z2 = yfcVar.e;
        g99 g99Var = vj9Var.c;
        TLRPC.Document document = starGift.getDocument();
        if (document != null && ((tj9Var = vj9Var.d0) == null || vj9Var.c0 != document.id)) {
            vj9Var.c0 = document.id;
            if (tj9Var != null) {
                tj9Var.o(g99Var);
            }
            vj9Var.d0 = new tj9(3, vj9Var.b0, document);
        }
        if (vj9Var.d0 != null && g99Var.isAttachedToWindow()) {
            vj9Var.d0.b(g99Var);
        }
        CharSequence charSequence = starGift.title;
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.isEmpty(str)) {
            charSequence = ul.w1(charSequence, str, vj9Var.P);
        }
        if (starGift.availability_resale > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) fg6.E(starGift.availability_resale, ','));
            spannableStringBuilder.setSpan(new vfc(ul.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        vj9Var.k(charSequence, 0, vj9Var.d0);
        vj9Var.setChecked(z2);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new vj9(i, nvbVar, context);
    }
}
