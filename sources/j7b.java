// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class j7b extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new j7b());
    }

    public static sgc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        sgc L = sgc.L(j7b.class);
        L.d = i;
        L.A = i2;
        long j = tL_starsTopupOption.stars;
        L.C = j;
        L.m = kh6.H(' ', "StarsCount", (int) j);
        L.n = tL_starsTopupOption.loadingStorePrice ? null : lj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        L.H = tL_starsTopupOption;
        return L;
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        k7b k7bVar = (k7b) view;
        int i = sgcVar.A;
        CharSequence charSequence = sgcVar.m;
        CharSequence charSequence2 = sgcVar.n;
        io ioVar = k7bVar.e;
        TextView textView = k7bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        k7bVar.n = i;
        if (!equals) {
            k7bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (k7bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                k7bVar.f = spannableString;
                spannableString.setSpan(new tg6(bm.M(55.0f), ioVar), 0, k7bVar.f.length(), 33);
            }
            charSequence2 = k7bVar.f;
        }
        ioVar.setText(charSequence2);
        float f = kh6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * bm.M(2.66f)).setDuration(320L).setInterpolator(t63.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * bm.M(2.66f));
        }
        k7bVar.h = z;
        k7bVar.invalidate();
    }

    @Override // rgc
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.A == sgcVar2.A && sgcVar.d == sgcVar2.d && TextUtils.equals(sgcVar.n, sgcVar2.n);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new k7b(context, iwbVar);
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.d == sgcVar2.d;
    }
}
