// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nl9 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new nl9());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ol9 ol9Var = (ol9) view;
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) kicVar.H;
        int i = kicVar.A;
        String str = (String) kicVar.m;
        boolean z2 = kicVar.e;
        ol9Var.getClass();
        ShapeDrawable H = gyb.H(bm.M(20.0f), stargiftattributebackdrop.center_color | (-16777216));
        CharSequence charSequence = stargiftattributebackdrop.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = bm.x1(charSequence, str, ol9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new hic(bm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        ol9Var.k(charSequence, 0, H);
        ol9Var.setChecked(z2);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        ol9 ol9Var = new ol9(0, cybVar, context, false, false);
        ol9Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        ol9Var.c(gyb.y8, gyb.z8);
        ol9Var.h(-1, PorterDuff.Mode.MULTIPLY);
        ol9Var.c.setTranslationX(bm.M(2.0f));
        ol9Var.a(2);
        ol9Var.setBackground(null);
        return ol9Var;
    }
}
