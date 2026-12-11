// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class f7b extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new f7b());
    }

    public static ggc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        ggc L = ggc.L(f7b.class);
        L.d = i;
        L.A = i2;
        long j = tL_starsTopupOption.stars;
        L.C = j;
        L.m = jh6.H(' ', "StarsCount", (int) j);
        L.n = tL_starsTopupOption.loadingStorePrice ? null : mj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        L.H = tL_starsTopupOption;
        return L;
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        g7b g7bVar = (g7b) view;
        int i = ggcVar.A;
        CharSequence charSequence = ggcVar.m;
        CharSequence charSequence2 = ggcVar.n;
        io ioVar = g7bVar.e;
        TextView textView = g7bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        g7bVar.n = i;
        if (!equals) {
            g7bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (g7bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                g7bVar.f = spannableString;
                spannableString.setSpan(new sg6(am.M(55.0f), ioVar), 0, g7bVar.f.length(), 33);
            }
            charSequence2 = g7bVar.f;
        }
        ioVar.setText(charSequence2);
        float f = jh6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * am.M(2.66f)).setDuration(320L).setInterpolator(r63.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * am.M(2.66f));
        }
        g7bVar.h = z;
        g7bVar.invalidate();
    }

    @Override // fgc
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.A == ggcVar2.A && ggcVar.d == ggcVar2.d && TextUtils.equals(ggcVar.n, ggcVar2.n);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new g7b(context, ewbVar);
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.d == ggcVar2.d;
    }
}
