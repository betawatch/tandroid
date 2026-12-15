// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ul9 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new ul9());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        vl9 vl9Var = (vl9) view;
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) kicVar.H;
        int i = kicVar.A;
        String str = (String) kicVar.m;
        boolean z2 = kicVar.e;
        jb9 jb9Var = vl9Var.c;
        tl9 tl9Var = vl9Var.d0;
        if (tl9Var == null || vl9Var.c0 != stargiftattributemodel.document.id) {
            vl9Var.c0 = stargiftattributemodel.document.id;
            if (tl9Var != null) {
                tl9Var.o(jb9Var);
            }
            vl9Var.d0 = new tl9(3, vl9Var.b0, stargiftattributemodel.document);
        }
        if (jb9Var.isAttachedToWindow()) {
            vl9Var.d0.b(jb9Var);
        }
        CharSequence charSequence = stargiftattributemodel.name;
        if (!TextUtils.isEmpty(str)) {
            charSequence = bm.x1(charSequence, str, vl9Var.P);
        }
        if (i > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
            spannableStringBuilder.append((CharSequence) "  ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(i));
            spannableStringBuilder.setSpan(new hic(bm.o()), length, spannableStringBuilder.length(), 33);
            charSequence = spannableStringBuilder;
        }
        vl9Var.k(charSequence, 0, vl9Var.d0);
        vl9Var.setChecked(z2);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new vl9(i, cybVar, context);
    }
}
