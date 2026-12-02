// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class di9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new di9());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ci9 ci9Var;
        ei9 ei9Var = (ei9) view;
        TL_stars.StarGift starGift = (TL_stars.StarGift) cecVar.H;
        String str = (String) cecVar.m;
        boolean z2 = cecVar.e;
        o79 o79Var = ei9Var.c;
        TLRPC.Document document = starGift.getDocument();
        if (document != null && ((ci9Var = ei9Var.b0) == null || ei9Var.a0 != document.id)) {
            ei9Var.a0 = document.id;
            if (ci9Var != null) {
                ci9Var.o(o79Var);
            }
            ei9Var.b0 = new ci9(3, ei9Var.W, document);
        }
        if (ei9Var.b0 != null && o79Var.isAttachedToWindow()) {
            ei9Var.b0.b(o79Var);
        }
        CharSequence charSequence = starGift.title;
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.isEmpty(str)) {
            charSequence = ol.v1(charSequence, str, ei9Var.P);
        }
        if (starGift.availability_resale > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) pf6.E(starGift.availability_resale, ','));
            spannableStringBuilder.setSpan(new zdc(ol.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        ei9Var.j(charSequence, 0, ei9Var.b0);
        ei9Var.setChecked(z2);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new ei9(i, stbVar, context);
    }
}
