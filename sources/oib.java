// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class oib extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new oib());
    }

    public static htc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        htc M = htc.M(oib.class);
        M.d = i;
        M.A = i2;
        long j = tL_starsTopupOption.stars;
        M.C = j;
        M.m = xo6.H(' ', "StarsCount", (int) j);
        M.n = tL_starsTopupOption.loadingStorePrice ? null : yk0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        M.H = tL_starsTopupOption;
        return M;
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        pib pibVar = (pib) view;
        int i = htcVar.A;
        CharSequence charSequence = htcVar.m;
        CharSequence charSequence2 = htcVar.n;
        kp kpVar = pibVar.e;
        TextView textView = pibVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        pibVar.n = i;
        if (!equals) {
            pibVar.r.f(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (pibVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                pibVar.f = spannableString;
                spannableString.setSpan(new go6(cn.M(55.0f), kpVar), 0, pibVar.f.length(), 33);
            }
            charSequence2 = pibVar.f;
        }
        kpVar.setText(charSequence2);
        float f = xo6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * cn.M(2.66f)).setDuration(320L).setInterpolator(m93.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * cn.M(2.66f));
        }
        pibVar.h = z;
        pibVar.invalidate();
    }

    @Override // gtc
    public final boolean c(htc htcVar, htc htcVar2) {
        return htcVar.A == htcVar2.A && htcVar.d == htcVar2.d && TextUtils.equals(htcVar.n, htcVar2.n);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new pib(context, h8cVar);
    }

    @Override // gtc
    public final boolean e(htc htcVar, htc htcVar2) {
        return htcVar.d == htcVar2.d;
    }
}
