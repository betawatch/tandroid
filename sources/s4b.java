// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        L.m = pf6.H(' ', "StarsCount", (int) j);
        L.n = tL_starsTopupOption.loadingStorePrice ? null : aj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        L.H = tL_starsTopupOption;
        return L;
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        t4b t4bVar = (t4b) view;
        int i = cecVar.A;
        CharSequence charSequence = cecVar.m;
        CharSequence charSequence2 = cecVar.n;
        un unVar = t4bVar.e;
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
                spannableString.setSpan(new ye6(ol.M(55.0f), unVar), 0, t4bVar.f.length(), 33);
            }
            charSequence2 = t4bVar.f;
        }
        unVar.setText(charSequence2);
        float f = pf6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * ol.M(2.66f)).setDuration(320L).setInterpolator(j63.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * ol.M(2.66f));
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
