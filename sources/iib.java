// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class iib extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new iib());
    }

    public static lce i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        lce M = lce.M(iib.class);
        M.d = i;
        M.A = i2;
        long j = tL_starsTopupOption.stars;
        M.C = j;
        M.m = qo6.H(' ', "StarsCount", (int) j);
        M.n = tL_starsTopupOption.loadingStorePrice ? null : vk0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        M.H = tL_starsTopupOption;
        return M;
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        jib jibVar = (jib) view;
        int i = lceVar.A;
        CharSequence charSequence = lceVar.m;
        CharSequence charSequence2 = lceVar.n;
        ip ipVar = jibVar.e;
        TextView textView = jibVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        jibVar.n = i;
        if (!equals) {
            jibVar.r.f(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (jibVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                jibVar.f = spannableString;
                spannableString.setSpan(new zn6(an.M(55.0f), ipVar), 0, jibVar.f.length(), 33);
            }
            charSequence2 = jibVar.f;
        }
        ipVar.setText(charSequence2);
        float f = qo6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * an.M(2.66f)).setDuration(320L).setInterpolator(d93.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * an.M(2.66f));
        }
        jibVar.h = z;
        jibVar.invalidate();
    }

    @Override // kce
    public final boolean c(lce lceVar, lce lceVar2) {
        return lceVar.A == lceVar2.A && lceVar.d == lceVar2.d && TextUtils.equals(lceVar.n, lceVar2.n);
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new jib(context, krdVar);
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        return lceVar.d == lceVar2.d;
    }
}
