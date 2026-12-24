// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class rab extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new rab());
    }

    public static ykc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        ykc M = ykc.M(rab.class);
        M.d = i;
        M.A = i2;
        long j = tL_starsTopupOption.stars;
        M.C = j;
        M.m = wi6.H(' ', "StarsCount", (int) j);
        M.n = tL_starsTopupOption.loadingStorePrice ? null : mj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        M.H = tL_starsTopupOption;
        return M;
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        sab sabVar = (sab) view;
        int i = ykcVar.A;
        CharSequence charSequence = ykcVar.m;
        CharSequence charSequence2 = ykcVar.n;
        jo joVar = sabVar.e;
        TextView textView = sabVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        sabVar.n = i;
        if (!equals) {
            sabVar.r.f(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (sabVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                sabVar.f = spannableString;
                spannableString.setSpan(new fi6(bm.M(55.0f), joVar), 0, sabVar.f.length(), 33);
            }
            charSequence2 = sabVar.f;
        }
        joVar.setText(charSequence2);
        float f = wi6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * bm.M(2.66f)).setDuration(320L).setInterpolator(a73.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * bm.M(2.66f));
        }
        sabVar.h = z;
        sabVar.invalidate();
    }

    @Override // xkc
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.A == ykcVar2.A && ykcVar.d == ykcVar2.d && TextUtils.equals(ykcVar.n, ykcVar2.n);
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new sab(context, k0cVar);
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.d == ykcVar2.d;
    }
}
