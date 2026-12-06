// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n6b extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new n6b());
    }

    public static yfc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        yfc L = yfc.L(n6b.class);
        L.d = i;
        L.A = i2;
        long j = tL_starsTopupOption.stars;
        L.C = j;
        L.m = fg6.H(' ', "StarsCount", (int) j);
        L.n = tL_starsTopupOption.loadingStorePrice ? null : gj0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        L.H = tL_starsTopupOption;
        return L;
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        o6b o6bVar = (o6b) view;
        int i = yfcVar.A;
        CharSequence charSequence = yfcVar.m;
        CharSequence charSequence2 = yfcVar.n;
        ao aoVar = o6bVar.e;
        TextView textView = o6bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        o6bVar.n = i;
        if (!equals) {
            o6bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (o6bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                o6bVar.f = spannableString;
                spannableString.setSpan(new of6(ul.M(55.0f), aoVar), 0, o6bVar.f.length(), 33);
            }
            charSequence2 = o6bVar.f;
        }
        aoVar.setText(charSequence2);
        float f = fg6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * ul.M(2.66f)).setDuration(320L).setInterpolator(n63.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * ul.M(2.66f));
        }
        o6bVar.h = z;
        o6bVar.invalidate();
    }

    @Override // xfc
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.A == yfcVar2.A && yfcVar.d == yfcVar2.d && TextUtils.equals(yfcVar.n, yfcVar2.n);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new o6b(context, nvbVar);
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.d == yfcVar2.d;
    }
}
