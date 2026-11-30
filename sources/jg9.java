// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class jg9 extends zbc {
    public static final /* synthetic */ int b = 0;

    static {
        zbc.h(new jg9());
    }

    @Override // zbc
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        ig9 ig9Var;
        kg9 kg9Var = (kg9) view;
        TL_stars.StarGift starGift = (TL_stars.StarGift) accVar.H;
        String str = (String) accVar.m;
        boolean z2 = accVar.e;
        s59 s59Var = kg9Var.c;
        TLRPC.Document document = starGift.getDocument();
        if (document != null && ((ig9Var = kg9Var.b0) == null || kg9Var.a0 != document.id)) {
            kg9Var.a0 = document.id;
            if (ig9Var != null) {
                ig9Var.o(s59Var);
            }
            kg9Var.b0 = new ig9(3, kg9Var.W, document);
        }
        if (kg9Var.b0 != null && s59Var.isAttachedToWindow()) {
            kg9Var.b0.b(s59Var);
        }
        CharSequence charSequence = starGift.title;
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.isEmpty(str)) {
            charSequence = hl.v1(charSequence, str, kg9Var.P);
        }
        if (starGift.availability_resale > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) xd6.E(starGift.availability_resale, ','));
            spannableStringBuilder.setSpan(new xbc(hl.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        kg9Var.j(charSequence, 0, kg9Var.b0);
        kg9Var.setChecked(z2);
    }

    @Override // zbc
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new kg9(i, trbVar, context);
    }
}
