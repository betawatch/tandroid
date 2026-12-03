// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class s4b extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new s4b());
    }

    public static cec i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        cec L = cec.L(s4b.class);
        L.d = i;
        L.A = i2;
        long j = tL_starsTopupOption.stars;
        L.C = j;
        L.m = qf6.H(' ', "StarsCount", (int) j);
        L.n = tL_starsTopupOption.loadingStorePrice ? null : bj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        L.H = tL_starsTopupOption;
        return L;
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        t4b t4bVar = (t4b) view;
        int i = cecVar.A;
        CharSequence charSequence = cecVar.m;
        CharSequence charSequence2 = cecVar.n;
        vn vnVar = t4bVar.e;
        TextView textView = t4bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        t4bVar.n = i;
        if (!equals) {
            t4bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (t4bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                t4bVar.f = spannableString;
                spannableString.setSpan(new ze6(pl.M(55.0f), vnVar), 0, t4bVar.f.length(), 33);
            }
            charSequence2 = t4bVar.f;
        }
        vnVar.setText(charSequence2);
        float f = qf6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * pl.M(2.66f)).setDuration(320L).setInterpolator(k63.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * pl.M(2.66f));
        }
        t4bVar.h = z;
        t4bVar.invalidate();
    }

    @Override // bec
    public final boolean c(cec cecVar, cec cecVar2) {
        return cecVar.A == cecVar2.A && cecVar.d == cecVar2.d && TextUtils.equals(cecVar.n, cecVar2.n);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new t4b(context, stbVar);
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d;
    }
}
