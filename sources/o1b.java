// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o1b extends sac {
    public static final /* synthetic */ int b = 0;

    static {
        sac.h(new o1b());
    }

    public static tac i(int i, int i2, TL_stars.TL_starsTopupOption tL_starsTopupOption) {
        tac K = tac.K(o1b.class);
        K.d = i;
        K.A = i2;
        long j = tL_starsTopupOption.stars;
        K.C = j;
        K.m = sc6.H(' ', "StarsCount", (int) j);
        K.n = tL_starsTopupOption.loadingStorePrice ? null : di0.h().e(tL_starsTopupOption.amount, tL_starsTopupOption.currency);
        K.H = tL_starsTopupOption;
        return K;
    }

    @Override // sac
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        p1b p1bVar = (p1b) view;
        int i = tacVar.A;
        CharSequence charSequence = tacVar.m;
        CharSequence charSequence2 = tacVar.n;
        hn hnVar = p1bVar.e;
        TextView textView = p1bVar.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        p1bVar.n = i;
        if (!equals) {
            p1bVar.r.e(true, i);
        }
        textView.setText(charSequence);
        if (charSequence2 == null) {
            if (p1bVar.f == null) {
                SpannableString spannableString = new SpannableString("x");
                p1bVar.f = spannableString;
                spannableString.setSpan(new cc6(gl.M(55.0f), hnVar), 0, p1bVar.f.length(), 33);
            }
            charSequence2 = p1bVar.f;
        }
        hnVar.setText(charSequence2);
        float f = sc6.a0 ? -1.0f : 1.0f;
        if (equals) {
            textView.animate().translationX(f * (i - 1) * gl.M(2.66f)).setDuration(320L).setInterpolator(t43.h).start();
        } else {
            textView.setTranslationX(f * (i - 1) * gl.M(2.66f));
        }
        p1bVar.h = z;
        p1bVar.invalidate();
    }

    @Override // sac
    public final boolean c(tac tacVar, tac tacVar2) {
        return tacVar.A == tacVar2.A && tacVar.d == tacVar2.d && TextUtils.equals(tacVar.n, tacVar2.n);
    }

    @Override // sac
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new p1b(context, kqbVar);
    }

    @Override // sac
    public final boolean e(tac tacVar, tac tacVar2) {
        return tacVar.d == tacVar2.d;
    }
}
