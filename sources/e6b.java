// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class e6b extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new e6b());
    }

    public static rfc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        rfc L = rfc.L(e6b.class);
        L.d = i;
        L.A = i2;
        long j = tL_starsTopupOption.stars;
        L.C = j;
        L.m = ag6.H(' ', "StarsCount", (int) j);
        L.n = tL_starsTopupOption.loadingStorePrice ? null : bj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        L.H = tL_starsTopupOption;
        return L;
    }

    @Override // qfc
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        f6b f6bVar = (f6b) view;
        int i = rfcVar.A;
        CharSequence charSequence = rfcVar.m;
        CharSequence charSequence2 = rfcVar.n;
        vn vnVar = f6bVar.e;
        TextView textView = f6bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        f6bVar.n = i;
        if (!equals) {
            f6bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (f6bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                f6bVar.f = spannableString;
                spannableString.setSpan(new jf6(pl.M(55.0f), vnVar), 0, f6bVar.f.length(), 33);
            }
            charSequence2 = f6bVar.f;
        }
        vnVar.setText(charSequence2);
        float f = ag6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * pl.M(2.66f)).setDuration(320L).setInterpolator(j63.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * pl.M(2.66f));
        }
        f6bVar.h = z;
        f6bVar.invalidate();
    }

    @Override // qfc
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.A == rfcVar2.A && rfcVar.d == rfcVar2.d && TextUtils.equals(rfcVar.n, rfcVar2.n);
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new f6b(context, hvbVar);
    }

    @Override // qfc
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.d == rfcVar2.d;
    }
}
