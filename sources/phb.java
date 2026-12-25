// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class phb extends xrc {
    public static final /* synthetic */ int b = 0;

    static {
        xrc.h(new phb());
    }

    public static yrc i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        yrc M = yrc.M(phb.class);
        M.d = i;
        M.A = i2;
        long j = tL_starsTopupOption.stars;
        M.C = j;
        M.m = uo6.H(' ', "StarsCount", (int) j);
        M.n = tL_starsTopupOption.loadingStorePrice ? null : yk0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        M.H = tL_starsTopupOption;
        return M;
    }

    @Override // xrc
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        qhb qhbVar = (qhb) view;
        int i = yrcVar.A;
        CharSequence charSequence = yrcVar.m;
        CharSequence charSequence2 = yrcVar.n;
        kp kpVar = qhbVar.e;
        TextView textView = qhbVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        qhbVar.n = i;
        if (!equals) {
            qhbVar.r.f(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (qhbVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                qhbVar.f = spannableString;
                spannableString.setSpan(new do6(cn.M(55.0f), kpVar), 0, qhbVar.f.length(), 33);
            }
            charSequence2 = qhbVar.f;
        }
        kpVar.setText(charSequence2);
        float f = uo6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * cn.M(2.66f)).setDuration(320L).setInterpolator(k93.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * cn.M(2.66f));
        }
        qhbVar.h = z;
        qhbVar.invalidate();
    }

    @Override // xrc
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.A == yrcVar2.A && yrcVar.d == yrcVar2.d && TextUtils.equals(yrcVar.n, yrcVar2.n);
    }

    @Override // xrc
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new qhb(context, z6cVar);
    }

    @Override // xrc
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        return yrcVar.d == yrcVar2.d;
    }
}
