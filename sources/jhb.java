// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class jhb extends yae {
    public static final /* synthetic */ int b = 0;

    static {
        yae.h(new jhb());
    }

    public static zae i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        zae M = zae.M(jhb.class);
        M.d = i;
        M.A = i2;
        long j = tL_starsTopupOption.stars;
        M.C = j;
        M.m = oo6.H(' ', "StarsCount", (int) j);
        M.n = tL_starsTopupOption.loadingStorePrice ? null : vk0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        M.H = tL_starsTopupOption;
        return M;
    }

    @Override // yae
    public final void b(View view, zae zaeVar, boolean z, kce kceVar, qce qceVar) {
        khb khbVar = (khb) view;
        int i = zaeVar.A;
        CharSequence charSequence = zaeVar.m;
        CharSequence charSequence2 = zaeVar.n;
        ip ipVar = khbVar.e;
        TextView textView = khbVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        khbVar.n = i;
        if (!equals) {
            khbVar.r.f(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (khbVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                khbVar.f = spannableString;
                spannableString.setSpan(new xn6(an.M(55.0f), ipVar), 0, khbVar.f.length(), 33);
            }
            charSequence2 = khbVar.f;
        }
        ipVar.setText(charSequence2);
        float f = oo6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * an.M(2.66f)).setDuration(320L).setInterpolator(c93.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * an.M(2.66f));
        }
        khbVar.h = z;
        khbVar.invalidate();
    }

    @Override // yae
    public final boolean c(zae zaeVar, zae zaeVar2) {
        return zaeVar.A == zaeVar2.A && zaeVar.d == zaeVar2.d && TextUtils.equals(zaeVar.n, zaeVar2.n);
    }

    @Override // yae
    public final View d(Context context, pn9 pn9Var, int i, bqd bqdVar) {
        return new khb(context, bqdVar);
    }

    @Override // yae
    public final boolean e(zae zaeVar, zae zaeVar2) {
        return zaeVar.d == zaeVar2.d;
    }
}
