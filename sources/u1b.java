// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u1b extends dbc {
    public static final /* synthetic */ int b = 0;

    static {
        dbc.h(new u1b());
    }

    public static ebc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        ebc K = ebc.K(u1b.class);
        K.d = i;
        K.A = i2;
        long j = tL_starsTopupOption.stars;
        K.C = j;
        K.m = nd6.H(' ', "StarsCount", (int) j);
        K.n = tL_starsTopupOption.loadingStorePrice ? null : dj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        K.H = tL_starsTopupOption;
        return K;
    }

    @Override // dbc
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        v1b v1bVar = (v1b) view;
        int i = ebcVar.A;
        CharSequence charSequence = ebcVar.m;
        CharSequence charSequence2 = ebcVar.n;
        jo joVar = v1bVar.e;
        TextView textView = v1bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        v1bVar.n = i;
        if (!equals) {
            v1bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (v1bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                v1bVar.f = spannableString;
                spannableString.setSpan(new xc6(hm.L(55.0f), joVar), 0, v1bVar.f.length(), 33);
            }
            charSequence2 = v1bVar.f;
        }
        joVar.setText(charSequence2);
        float f = nd6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * hm.L(2.66f)).setDuration(320L).setInterpolator(r53.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * hm.L(2.66f));
        }
        v1bVar.h = z;
        v1bVar.invalidate();
    }

    @Override // dbc
    public final boolean c(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.A == ebcVar2.A && ebcVar.d == ebcVar2.d && TextUtils.equals(ebcVar.n, ebcVar2.n);
    }

    @Override // dbc
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new v1b(context, wqbVar);
    }

    @Override // dbc
    public final boolean e(ebc ebcVar, ebc ebcVar2) {
        return ebcVar.d == ebcVar2.d;
    }
}
