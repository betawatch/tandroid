// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r4b extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new r4b());
    }

    public static bec i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        bec L = bec.L(r4b.class);
        L.d = i;
        L.A = i2;
        long j = tL_starsTopupOption.stars;
        L.C = j;
        L.m = of6.H(' ', "StarsCount", (int) j);
        L.n = tL_starsTopupOption.loadingStorePrice ? null : aj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        L.H = tL_starsTopupOption;
        return L;
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        s4b s4bVar = (s4b) view;
        int i = becVar.A;
        CharSequence charSequence = becVar.m;
        CharSequence charSequence2 = becVar.n;
        un unVar = s4bVar.e;
        TextView textView = s4bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        s4bVar.n = i;
        if (!equals) {
            s4bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (s4bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                s4bVar.f = spannableString;
                spannableString.setSpan(new xe6(ol.M(55.0f), unVar), 0, s4bVar.f.length(), 33);
            }
            charSequence2 = s4bVar.f;
        }
        unVar.setText(charSequence2);
        float f = of6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * ol.M(2.66f)).setDuration(320L).setInterpolator(j63.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * ol.M(2.66f));
        }
        s4bVar.h = z;
        s4bVar.invalidate();
    }

    @Override // aec
    public final boolean c(bec becVar, bec becVar2) {
        return becVar.A == becVar2.A && becVar.d == becVar2.d && TextUtils.equals(becVar.n, becVar2.n);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new s4b(context, rtbVar);
    }

    @Override // aec
    public final boolean e(bec becVar, bec becVar2) {
        return becVar.d == becVar2.d;
    }
}
